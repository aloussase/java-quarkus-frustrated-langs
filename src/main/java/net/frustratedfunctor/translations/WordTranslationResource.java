package net.frustratedfunctor.translations;


import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/words")
public class WordTranslationResource {

    private final WordTranslationService words;

    public WordTranslationResource(WordTranslationService words) {
        this.words = words;
    }

    @Path("/{word}/translation")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public WordTranslation translation(
            @PathParam("word") String word,
            @QueryParam("lang") String lang
    ) {
        return words.translate(word, lang);
    }

}
