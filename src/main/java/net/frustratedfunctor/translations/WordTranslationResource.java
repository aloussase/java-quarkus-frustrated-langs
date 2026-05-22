package net.frustratedfunctor.translations;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestQuery;

@Path("/translate")
public class WordTranslationResource {

    private final WordTranslationService words;

    public WordTranslationResource(WordTranslationService words) {
        this.words = words;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public WordTranslation translate(@RestQuery("q") String word) {
        return words.translate(word);
    }

}
