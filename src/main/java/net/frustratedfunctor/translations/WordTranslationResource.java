package net.frustratedfunctor.translations;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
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
    public WordTranslation translation(@PathParam("word") String word) {
        return words.translate(word);
    }

}
