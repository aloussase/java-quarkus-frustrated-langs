package net.frustratedfunctor.translations;

import jakarta.enterprise.context.ApplicationScoped;
import net.frustratedfunctor.InvalidWordException;

@ApplicationScoped
public class WordTranslationService {

    private final WordTranslationRepository repository;

    public WordTranslationService(WordTranslationRepository repository) {
        this.repository = repository;
    }

    public WordTranslation translate(String word) {
        if (word == null || word.isEmpty()) {
            throw new InvalidWordException("The word cannot be empty:" + word);
        }

        final var wordDefs = repository.translationsForWord(word);

        return new WordTranslation(
                word,
                wordDefs
        );
    }

}
