package net.frustratedfunctor.translations;

import jakarta.enterprise.context.ApplicationScoped;
import net.frustratedfunctor.InvalidWordException;
import net.frustratedfunctor.core.Lang;

@ApplicationScoped
public class WordTranslationService {

    private final LanguageAwareTranslationsRepository repository;

    public WordTranslationService(LanguageAwareTranslationsRepository repository) {
        this.repository = repository;
    }

    public WordTranslation translate(String word, String lang) {
        if (word == null || word.isEmpty()) {
            throw new InvalidWordException("The word cannot be empty:" + word);
        }

        final var wordDefs = repository
                .translationsForWord(word, Lang.parseOrDefault(lang))
                .stream()
                .distinct()
                .limit(5)
                .toList();

        return new WordTranslation(
                word,
                wordDefs
        );
    }

}
