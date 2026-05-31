package net.frustratedfunctor.ui;

import java.util.List;

public record WordTranslationsDefinitions(
        List<String> translations,
        List<String> definitions
) {
}
