package net.frustratedfunctor.definitions;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class WordDefinitionService {

    private final LanguageAwareDefinitionsRepository definitions;

    public WordDefinitionService(LanguageAwareDefinitionsRepository definitions) {
        this.definitions = definitions;
    }

    public WordDefinition define(String word, String lang) {
        final var defs = definitions.definitionsForWord(word, lang);
        return new WordDefinition(word, defs);
    }

}
