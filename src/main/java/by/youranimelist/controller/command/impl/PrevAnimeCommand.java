package by.youranimelist.controller.command.impl;

import lombok.extern.log4j.Log4j2;
import by.youranimelist.controller.RedirectAddress;
import by.youranimelist.controller.RequestParameter;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import jakarta.servlet.http.HttpServletRequest;

/**
 * The PrevAnimeCommand class is an implementation of the Command interface.
 * It represents a command that handles the request to navigate to the previous page of anime listings.
 */
@Log4j2
public class PrevAnimeCommand implements Command {
    /**
     * Executes the command to navigate to the previous page of anime listings.
     *
     * @param request the HttpServletRequest object
     * @return the address for redirecting to the previous page of anime listings
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        String prevPageNumStr = request.getParameter(
                RequestParameter.PAGE_NUM.name().toLowerCase());

        int prevPageNum = Integer.parseInt(prevPageNumStr);
        int newPageNum = prevPageNum - 1;

        return RedirectAddress.ANIME_LIST.getAddress() + "&"
                + RequestParameter.PAGE_NUM.name().toLowerCase() + "=" + newPageNum;
    }
}
