package by.youranimelist.controller.command.impl;

import by.youranimelist.controller.RedirectAddress;
import by.youranimelist.controller.RequestParameter;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import by.youranimelist.service.UserService;
import by.youranimelist.service.exception.ServiceException;
import by.youranimelist.service.factory.ServiceFactory;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The UnbanCommand class is an implementation of the Command interface.
 * It represents a command that handles the request to unban a user.
 */
public class UnbanCommand implements Command {
    private static final Logger logger = LogManager.getLogger(UnbanCommand.class);
    /**
     * Executes the command to unban a user.
     *
     * @param request the HttpServletRequest object
     * @return the redirect address to the user's profile page
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        String userIdStr = request.getParameter(RequestParameter
                .USER_ID.name().toLowerCase());
        int userId = Integer.parseInt(userIdStr);
        UserService userService = ServiceFactory.getInstance().getUserService();
        try {
            userService.unban(userId);
        } catch (ServiceException e) {
            throw new CommandException("Exception in user banning!");
        }
        return RedirectAddress.PROFILE.getAddress() + "&"
                + RequestParameter.USER_ID.name().toLowerCase() + "=" + userId;
    }
}
