package net.frustratedfunctor.translations;

import java.util.List;

public interface WordTranslationRepository {

    /**
     * Get the list of translations for the given word.
     *
     * @param word The word to translate.
     * @return A list of all available translations for the given word.
     */
    List<String> translationsForWord(String word);

}
