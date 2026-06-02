package net.frustratedfunctor.ui;

import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import net.frustratedfunctor.definitions.WordDefinitionService;
import net.frustratedfunctor.translations.WordTranslationService;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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

}
