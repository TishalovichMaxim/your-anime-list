package by.youranimelist.controller.command.impl;

import lombok.extern.log4j.Log4j2;
import by.youranimelist.bean.User;
import by.youranimelist.controller.RedirectAddress;
import by.youranimelist.controller.RequestParameter;
import by.youranimelist.controller.SessionAttribute;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import by.youranimelist.service.UserService;
import by.youranimelist.service.exception.ServiceException;
import by.youranimelist.service.factory.ServiceFactory;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

/**
 * The DoLoginCommand class is an implementation of the Command interface.
 * It handles the request to log in a user and performs the necessary operations to authenticate the user.
 */
@Log4j2
public class DoLoginCommand implements Command {
    /**
     * Executes the command to log in a user and performs the necessary operations to authenticate the user.
     *
     * @param request the HttpServletRequest object
     * @return the address to redirect to after successful login
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        String login = request.getParameter(
                RequestParameter.LOGIN.name().toLowerCase());
        String password = request.getParameter(
                RequestParameter.PASSWORD.name().toLowerCase());

        UserService userService = ServiceFactory
                .getInstance().getUserService();
        User user;
        try {
            user = userService.login(login, password);
        } catch (ServiceException e) {
            throw new CommandException(e.getMessage());
        }

        HttpSession httpSession = request.getSession();
        if (user != null) {
            httpSession.setAttribute(SessionAttribute.USER.getName(), user);
            return RedirectAddress.LOGIN_SUCCESS.getAddress();
        }

        return RedirectAddress.LOGIN_FAILED.getAddress();
    }
}
