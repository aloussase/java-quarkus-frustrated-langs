package net.frustratedfunctor.definitions;

import java.util.List;

public interface WordDefinitionRepository {

    /**
     * Get a list of translations for the given word.
     *
     * @param word The word to get translations for.
     * @return A list of found translations for the word.
     */
    List<String> definitionsForWord(String word);

}
