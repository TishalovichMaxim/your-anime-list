package by.youranimelist.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Represents an anime with its properties such as ID, name, author name, rating, image path, and year.
 */
@Getter
@AllArgsConstructor
public class Anime {
    public static final int ID_STUB = -1;
    public static final float RATING_STUB = 6.0f;

    private final int id;
    private final String name;
    private final String authorName;
    private final float rating;
    private final String imagePath;
    private final int year;
    private final String description;
}
