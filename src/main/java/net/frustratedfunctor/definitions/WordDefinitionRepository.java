package net.frustratedfunctor.definitions;

import java.util.List;

public interface WordDefinitionRepository {

    /**
     * Get a list of definitions for the given word.
     *
     * @param word The word to get definitions for.
     * @return A list of found definitions for the word.
     */
    List<String> definitionsForWord(String word);

}
