package by.youranimelist.dao.factory;

import by.youranimelist.dao.AnimeDAO;
import by.youranimelist.dao.ReviewDAO;
import by.youranimelist.dao.UserDAO;
import by.youranimelist.dao.impl.SQLAnimeDAO;
import by.youranimelist.dao.impl.SQLAnimeReview;
import by.youranimelist.dao.impl.SQLUserDAO;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Factory of different DAO objects (singleton, accessed via {@code getInstance()}).
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class DAOFactory {
    @Getter
    private static final DAOFactory instance = new DAOFactory();

    private final UserDAO userDAO = new SQLUserDAO();
    private final AnimeDAO animeDAO = new SQLAnimeDAO();
    private final ReviewDAO reviewDAO = new SQLAnimeReview();
}
