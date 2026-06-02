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

@Path("/ui")
public class UiResource {

    private final WordDefinitionService definitions;
    private final WordTranslationService translations;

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
    ) {
        final var data = new WordTranslationsDefinitions(
                translations.translate(word).translations(),
                definitions.define(word, lang).definitions()
        );
        return index.data("translationsDefinitions", data);
    }

}
