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
 * The DoRegisterCommand class is an implementation of the Command interface.
 * It handles the request to register a new user and performs the necessary operations to create the user.
 */
@Log4j2
public class DoRegisterCommand implements Command {
    /**
     * Executes the command to register a new user and performs the necessary operations to create the user.
     *
     * @param request the HttpServletRequest object
     * @return the address to redirect to after successful registration
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        User user;
        String login = request.getParameter(
                RequestParameter.LOGIN.name().toLowerCase());
        String password = request.getParameter(
                RequestParameter.PASSWORD.name().toLowerCase());
        String confirmedPassword = request.getParameter(
                RequestParameter.CONFIRM_PASSWORD.name().toLowerCase());
        UserService userService = ServiceFactory.getInstance().getUserService();
        try {
            user = userService.register(login, password, confirmedPassword);
        } catch (ServiceException e) {
            logger.warn("Service register exception: {}", e.getMessage());
            throw new CommandException(e.getMessage());
        }

        if (user == null) {
            logger.info("Registration failed.");
            return RedirectAddress.REGISTRATION_FAILED.getAddress();
        }

        logger.info("Registration success.");
        HttpSession httpSession = request.getSession();
        httpSession.setAttribute(SessionAttribute.USER.getName(), user);
        return RedirectAddress.REGISTRATION_SUCCESS.getAddress();
    }
}
