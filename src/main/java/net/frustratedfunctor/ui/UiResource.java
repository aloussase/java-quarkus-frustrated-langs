package net.frustratedfunctor.ui;

import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import net.frustratedfunctor.definitions.WordDefinitionService;
import net.frustratedfunctor.translations.WordTranslationService;
import org.jboss.resteasy.reactive.PartType;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

@Path("/ui")
public class UiResource {

    private final WordDefinitionService definitions;
    private final WordTranslationService translations;

    private static final ExecutorService exec = Executors.newVirtualThreadPerTaskExecutor();

    @Location("pub/index.html")
    Template index;

    public UiResource(WordDefinitionService definitions, WordTranslationService translations) {
        this.definitions = definitions;
        this.translations = translations;
    }

    @Path("getTranslationsDefinitions")
    @POST
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance getTranslationsDefinitions(
            @FormParam("word") String word,
            @FormParam("lang") String lang
    ) throws Exception {
        final var encodedWord = URLEncoder.encode(word, StandardCharsets.UTF_8);
        final var f1 = exec.submit(() -> translations.translate(encodedWord, lang).translations());
        final var f2 = exec.submit(() -> definitions.define(encodedWord, lang).definitions());
        // TODO: Handle error
        final var data = new WordTranslationsDefinitions(f1.get(), f2.get());
        return index.data("translationsDefinitions", data);
    }

    // TODO: Use SSE to run this in the background and notify client when process is done.

    @Path("ankiExport")
    @POST
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response exportToAnki(
            @RestForm("lang") String lang,
            @PartType(MediaType.MULTIPART_FORM_DATA)
            @RestForm("anki-export") FileUpload fileUpload
    ) throws Exception {
        final var file = fileUpload.uploadedFile().toFile();
        final var sb = new StringBuilder(
                """
                        #separator:Tab
                        #html:true
                        #notetype:Basic
                        #deck:%s
                        """.formatted("CHANGEME") // TODO: Allow customizing deck name.
        );

        try (
                final var reader = new InputStreamReader(new FileInputStream(file));
                final var br = new BufferedReader(reader)
        ) {
            final var words = br.lines().toList();
            for (final var word : words) {
                final var def = definitions.define(word, lang);
                sb.append(def.word())
                        .append("\t")
                        .append("<ul>")
                        .append(
                                def.definitions()
                                        .stream()
                                        .limit(3)
                                        .map("<li>%s</li>"::formatted)
                                        .collect(Collectors.joining())
                        )
                        .append("</ul>")
                        .append("\n");
                Thread.sleep(500);
            }
        }

        final var contents = sb.toString();
        return Response.ok()
                .header("Content-Disposition", "attachment; filename=\"anki.txt\"")
                .header("Content-Length", contents.length())
                .entity(contents)
                .build();
    }

}
