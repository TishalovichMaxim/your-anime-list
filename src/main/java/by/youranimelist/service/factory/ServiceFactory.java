package by.youranimelist.service.factory;

import by.youranimelist.service.AnimeService;
import by.youranimelist.service.ImageService;
import by.youranimelist.service.ReviewService;
import by.youranimelist.service.UserService;
import by.youranimelist.service.impl.AnimeServiceImpl;
import by.youranimelist.service.impl.ImageServiceImpl;
import by.youranimelist.service.impl.ReviewServiceImpl;
import by.youranimelist.service.impl.UserServiceImpl;

/**
 * The ServiceFactory class is responsible for creating instances of various service classes.
 * It follows the Singleton design pattern, ensuring that only one instance of the factory is created.
 */
public final class ServiceFactory {
    /**
     * The singleton instance of the ServiceFactory.
     */
    private static final ServiceFactory instance = new ServiceFactory();

    /**
     * The instance of the AnimeService.
     */
    private final AnimeService animeService = new AnimeServiceImpl();

    /**
     * The instance of the UserService.
     */
    private final UserService userService = new UserServiceImpl();

    /**
     * The instance of the ReviewService.
     */
    private final ReviewService reviewService = new ReviewServiceImpl();

    /**
     * The instance of the ImageService.
     */
    private final ImageService imageService = new ImageServiceImpl();

    /**
     * Private constructor to prevent external instantiation of the ServiceFactory class.
     */
    private ServiceFactory() {
    }

    /**
     * Returns the instance of the ServiceFactory.
     *
     * @return the ServiceFactory instance
     */
    public static ServiceFactory getInstance() {
        return instance;
    }

    /**
     * Returns the instance of the AnimeService.
     *
     * @return the AnimeService instance
     */
    public AnimeService getAnimeService() {
        return animeService;
    }

    /**
     * Returns the instance of the UserService.
     *
     * @return the UserService instance
     */
    public UserService getUserService() {
        return userService;
    }

    /**
     * Returns the instance of the ReviewService.
     *
     * @return the ReviewService instance
     */
    public ReviewService getReviewService() {
        return reviewService;
    }

    /**
     * Returns the instance of the ImageService.
     *
     * @return the ImageService instance
     */
    public ImageService getImageService() {
        return imageService;
    }
}
