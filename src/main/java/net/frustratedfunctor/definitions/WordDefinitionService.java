package net.frustratedfunctor.definitions;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class WordDefinitionService {

    private final WordDefinitionRepository definitions;

    public WordDefinitionService(WordDefinitionRepository definitions) {
        this.definitions = definitions;
    }

    public WordDefinition define(String word) {
        return new WordDefinition(
                word,
                definitions.definitionsForWord(word)
        );
    }

}
