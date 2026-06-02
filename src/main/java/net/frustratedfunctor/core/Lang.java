package net.frustratedfunctor.core;

import java.util.Optional;

public enum Lang {
    French("fr"),
    German("de");

    public final String code;

    public final static Lang DEFAULT = French;

    Lang(String code) {
        this.code = code;
    }

    public static Optional<Lang> parse(String s) {
        return Optional.ofNullable(switch (s.toLowerCase()) {
            case "fr" -> Lang.French;
            case "de" -> Lang.German;
            default -> null;
        });
    }

    public static Lang parseOrDefault(String s) {
        return parse(s).orElse(DEFAULT);
    }
}
