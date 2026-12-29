package by.youranimelist.controller.command.impl;

import lombok.extern.log4j.Log4j2;
import by.youranimelist.controller.RedirectAddress;
import by.youranimelist.controller.RequestParameter;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import by.youranimelist.service.UserService;
import by.youranimelist.service.exception.ServiceException;
import by.youranimelist.service.factory.ServiceFactory;
import jakarta.servlet.http.HttpServletRequest;

/**
 * The BanCommand class is an implementation of the Command interface.
 * It handles the request to ban a user and redirects to the user's profile page.
 */
@Log4j2
public class BanCommand implements Command {
    /**
     * Executes the command to ban a user and redirects to the user's profile page.
     *
     * @param request the HttpServletRequest object
     * @return the address to redirect to
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        String userIdStr = request.getParameter(RequestParameter.USER_ID.name().toLowerCase());
        int userId = Integer.parseInt(userIdStr);
        UserService userService = ServiceFactory.getInstance().getUserService();
        try {
            userService.ban(userId);
        } catch (ServiceException e) {
            logger.warn("Exception in user banning: {}", e.getMessage());
            throw new CommandException(e.getMessage());
        }
        logger.info("User successfully banned.");
        return RedirectAddress.PROFILE.getAddress() + "&"
                + RequestParameter.USER_ID.name().toLowerCase() + "=" + userId;
    }
}
