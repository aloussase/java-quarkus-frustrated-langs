package net.frustratedfunctor.definitions;

import jakarta.enterprise.context.ApplicationScoped;
import net.frustratedfunctor.core.Lang;

import java.util.List;

@ApplicationScoped
public class LanguageAwareDefinitionsRepository implements WordDefinitionRepository {
    private final FrenchWordDefinitionRepository french;
    private final GermanWordDefinitionRepository german;

    public LanguageAwareDefinitionsRepository(FrenchWordDefinitionRepository french, GermanWordDefinitionRepository german) {
        this.french = french;
        this.german = german;
    }

    @Override
    public List<String> definitionsForWord(String word) {
        return french.definitionsForWord(word);
    }

    public List<String> definitionsForWord(String word, String lang) {
        return switch (Lang.parseOrDefault(lang)) {
            case French -> french.definitionsForWord(word);
            case German -> german.definitionsForWord(word);
        };
    }
}
