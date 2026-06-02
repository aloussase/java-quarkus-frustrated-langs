package net.frustratedfunctor.translations;

import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import org.jsoup.Jsoup;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class FrenchWordTranslationRepository implements WordTranslationRepository {

    @Override
    public List<String> translationsForWord(String word) {
        try {
            final var larousseUrl = URI.create("https://www.larousse.fr/dictionnaires/francais-anglais/" + word).toURL();
            final var doc = Jsoup.parse(larousseUrl, 10_000);

            final var defs = doc.select("li.itemZONESEM");
            final var wordDefs = new ArrayList<String>();

            for (final var def : defs) {
                final var translation = def.selectFirst("span.Traduction");
                if (translation != null) {
                    wordDefs.add(translation.text());
                }
            }

            return wordDefs;
        } catch (Exception e) {
            Log.error("", e);
            return new ArrayList<>();
        }
    }
}
