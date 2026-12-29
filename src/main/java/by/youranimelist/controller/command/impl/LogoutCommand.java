package by.youranimelist.controller.command.impl;

import lombok.extern.log4j.Log4j2;
import by.youranimelist.controller.JspPage;
import by.youranimelist.controller.SessionAttribute;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

/**
 * The LogoutCommand class is an implementation of the Command interface.
 * It handles the request to log out the user.
 */
@Log4j2
public class LogoutCommand implements Command {
    /**
     * Executes the command to log out the user.
     *
     * @param request the HttpServletRequest object
     * @return the name of the anime list page JSP
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        HttpSession httpSession = request.getSession();
        httpSession.setAttribute(SessionAttribute.USER.getName(), null);
        AnimeListCommand animeListCommand = new AnimeListCommand();
        animeListCommand.execute(request);
        return JspPage.ANIME_LIST.getName();
    }
}
