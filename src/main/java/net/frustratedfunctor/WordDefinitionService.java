package net.frustratedfunctor;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class WordDefinitionService {

    public WordDefinition search(String word) {
        if (word == null || word.isEmpty()) {
            throw new InvalidWordException("The word cannot be empty");
        }
        return null;
    }

}
