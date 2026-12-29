package by.youranimelist.controller;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/*
 * SessionAttribute enum.
 * Defines session attribute names.
 */
@Getter
@RequiredArgsConstructor
public enum SessionAttribute {
    LANGUAGE("lang"),
    USER("user")
    ;

    private final String name;
}
