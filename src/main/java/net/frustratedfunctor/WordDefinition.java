package net.frustratedfunctor;

import java.util.List;

public record WordDefinition(
        String word,
        List<String> definitions
) {
}
