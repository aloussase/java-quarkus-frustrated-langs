package net.frustratedfunctor.translations;

import java.util.List;

public record WordTranslation(
        String word,
        List<String> translations
) {
}
