package by.youranimelist.controller;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * JspPage is an enumeration class that defines the JSP pages used in the application.
 * It provides the names of the JSP pages as constants and a method to retrieve the name of a page.
 */
@Getter
@RequiredArgsConstructor
public enum JspPage {
    ANIME_LIST("/anime_list.jsp"),
    LOGIN_PAGE("/login.jsp"),
    REGISTER_PAGE("/register.jsp"),
    ERROR_PAGE("/error.jsp"),
    ANIME("/anime_page.jsp"),
    PROFILE("/profile.jsp"),
    ADD_ANIME("/add_anime.jsp");

    private final String name;
}
