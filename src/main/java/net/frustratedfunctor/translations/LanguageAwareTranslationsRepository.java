package net.frustratedfunctor.translations;

import jakarta.enterprise.context.ApplicationScoped;
import net.frustratedfunctor.core.Lang;

import java.util.List;

@ApplicationScoped
public class LanguageAwareTranslationsRepository implements WordTranslationRepository {
    private final FrenchWordTranslationRepository french;
    private final GermanWordTranslationRepository german;

    public LanguageAwareTranslationsRepository(FrenchWordTranslationRepository french, GermanWordTranslationRepository german) {
        this.french = french;
        this.german = german;
    }

    @Override
    public List<String> translationsForWord(String word) {
        return translationsForWord(word, Lang.DEFAULT);
    }

    public List<String> translationsForWord(String word, Lang lang) {
        return switch (lang) {
            case French -> french.translationsForWord(word);
            case German -> german.translationsForWord(word);
        };
    }
}
