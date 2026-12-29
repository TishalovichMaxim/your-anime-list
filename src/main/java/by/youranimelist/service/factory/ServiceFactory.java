package by.youranimelist.service.factory;

import by.youranimelist.service.AnimeService;
import by.youranimelist.service.ImageService;
import by.youranimelist.service.ReviewService;
import by.youranimelist.service.UserService;
import by.youranimelist.service.impl.AnimeServiceImpl;
import by.youranimelist.service.impl.ImageServiceImpl;
import by.youranimelist.service.impl.ReviewServiceImpl;
import by.youranimelist.service.impl.UserServiceImpl;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * The ServiceFactory class is responsible for creating instances of various service classes.
 * It follows the Singleton design pattern, ensuring that only one instance of the factory is created.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ServiceFactory {
    @Getter
    private static final ServiceFactory instance = new ServiceFactory();

    private final AnimeService animeService = new AnimeServiceImpl();
    private final UserService userService = new UserServiceImpl();
    private final ReviewService reviewService = new ReviewServiceImpl();
    private final ImageService imageService = new ImageServiceImpl();
}
