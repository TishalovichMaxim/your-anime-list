package by.youranimelist.view;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * This class represents the language of the application.
 */
@Getter
@RequiredArgsConstructor
public enum Language {
    ENGLISH("en"),
    RUSSIAN("ru")
    ;

    /**
     * Short name of the language.
     */
    private final String name;
}
