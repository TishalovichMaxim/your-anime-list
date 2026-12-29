package by.youranimelist.controller.command.impl;

import lombok.extern.log4j.Log4j2;
import by.youranimelist.bean.User;
import by.youranimelist.controller.JspPage;
import by.youranimelist.controller.RequestAttribute;
import by.youranimelist.controller.RequestParameter;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import by.youranimelist.service.UserService;
import by.youranimelist.service.exception.ServiceException;
import by.youranimelist.service.factory.ServiceFactory;
import jakarta.servlet.http.HttpServletRequest;

/**
 * The ProfileCommand class is an implementation of the Command interface.
 * It represents a command that handles the request to view a user's profile.
 */
@Log4j2
public class ProfileCommand implements Command {
    /**
     * Executes the command to view a user's profile.
     *
     * @param request the HttpServletRequest object
     * @return the name of the JSP page for displaying the user's profile
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        User user = null;
        String userId = request.getParameter(
                RequestParameter.USER_ID.name().toLowerCase());
        if (userId != null) {
            int id = Integer.parseInt(request.getParameter(
                    RequestParameter.USER_ID.name().toLowerCase()));
            UserService userService = ServiceFactory.getInstance().getUserService();
            try {
                user = userService.getUser(id);
            } catch (ServiceException e) {
                throw new CommandException(e.getMessage());
            }
        }
        if (user == null) {
            throw new CommandException("Unknown user id!");
        }
        request.setAttribute(RequestAttribute
                .CURRENT_USER.name().toLowerCase(), user);
        return JspPage.PROFILE.getName();
    }
}
