package net.frustratedfunctor.translations;

import jakarta.enterprise.context.ApplicationScoped;
import net.frustratedfunctor.core.Lang;

import java.util.List;

@ApplicationScoped
public class LanguageAwareTranslationsRepository implements WordTranslationRepository {
    private final FrenchWordTranslationRepository french;

    public LanguageAwareTranslationsRepository(FrenchWordTranslationRepository french) {
        this.french = french;
    }

    @Override
    public List<String> translationsForWord(String word) {
        return translationsForWord(word, Lang.DEFAULT);
    }

    public List<String> translationsForWord(String word, Lang lang) {
        return switch (lang) {
            case French -> french.translationsForWord(word);
            case German -> List.of("NOT IMPLEMENTED");
        };
    }
}
