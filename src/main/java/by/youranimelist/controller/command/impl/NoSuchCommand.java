package by.youranimelist.controller.command.impl;

import by.youranimelist.controller.JspPage;
import by.youranimelist.controller.RedirectAddress;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import jakarta.servlet.http.HttpServletRequest;

/**
 * The NoSuchCommand class is an implementation of the Command interface.
 * It handles the case when there is no corresponding command for a given request.
 */
public class NoSuchCommand implements Command {
    /**
     * Executes the command when there is no corresponding command for a given request.
     *
     * @param request the HttpServletRequest object
     * @return the name of the error JSP page
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        if (request.getMethod().equals("POST")) {
            return RedirectAddress.ERROR.getAddress();
        }
        return JspPage.ERROR_PAGE.getName();
    }
}
