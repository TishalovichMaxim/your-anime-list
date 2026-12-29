package by.youranimelist.controller.command.impl;

import by.youranimelist.controller.RequestParameter;
import by.youranimelist.controller.SessionAttribute;
import by.youranimelist.controller.command.Command;
import by.youranimelist.controller.command.exception.CommandException;
import by.youranimelist.view.Language;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The ChangeLanguageCommand class is an implementation of the Command interface.
 * It handles the request to change the language and updates the language attribute in the session.
 */
public class ChangeLanguageCommand implements Command {
    private static final Logger logger = LogManager.getLogger(ChangeLanguageCommand.class);
    /**
     * Executes the command to change the language and updates the language attribute in the session.
     *
     * @param request the HttpServletRequest object
     * @return the name of the page to redirect to
     * @throws CommandException if an error occurs while executing the command
     */
    @Override
    public String execute(HttpServletRequest request) throws CommandException {
        String languageName = request.getParameter(RequestParameter
                .LANGUAGE.name().toLowerCase());
        String pageName = request.getParameter(RequestParameter
                .CURR_PAGE_NAME.name().toLowerCase());

        if (languageName == null || pageName == null) {
            logger.info("Uncorrected parameters in changing language");
            throw new CommandException("Change language parameters are incorrect!");
        }

        Language language = Language.valueOf(languageName.toUpperCase());
        HttpSession httpSession = request.getSession();
        logger.info("Setting language = {}", languageName);
        httpSession.setAttribute(SessionAttribute.LANGUAGE.getName(), language);
        return pageName;
    }
}
