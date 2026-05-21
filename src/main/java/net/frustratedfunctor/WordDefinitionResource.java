package net.frustratedfunctor;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.jboss.resteasy.reactive.RestQuery;

@Path("/search")
public class WordDefinitionResource {

    private final WordDefinitionService words;

    public WordDefinitionResource(WordDefinitionService words) {
        this.words = words;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public WordDefinition search(@RestQuery String word) {
        final var definition = words.search(word);
        return definition;
    }

}
