package net.frustratedfunctor.translations;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import net.frustratedfunctor.InvalidWordException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.stream.Stream;

@QuarkusTest
class WordTranslationServiceTest {

    @InjectMock
    LanguageAwareTranslationsRepository repository;

    @MethodSource("strings")
    @ParameterizedTest
    void givenInvalidWordWhenTranslateThenExceptionIsThrown(String s) {
        Mockito.when(repository.translationsForWord(s))
                .thenReturn(Collections.emptyList());

        final var sut = new WordTranslationService(repository);

        Assertions.assertThrows(
                InvalidWordException.class,
                () -> sut.translate(s, "fr")
        );
    }

    static Stream<Arguments> strings() {
        return Stream.of(
                Arguments.of(""),
                Arguments.of((String) null)
        );
    }
}