package net.frustratedfunctor.definitions;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/words")
public class WordDefinitionResource {

    private final WordDefinitionService definitions;

    public WordDefinitionResource(WordDefinitionService definitions) {
        this.definitions = definitions;
    }

    @Path("/{word}/definition")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public WordDefinition definition(
            @PathParam("word") String word,
            @QueryParam("lang") String lang
    ) {
        return definitions.define(word, lang);
    }

}
