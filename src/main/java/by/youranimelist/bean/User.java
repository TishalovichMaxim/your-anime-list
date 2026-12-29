package by.youranimelist.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * The User class represents a user in the system.
 */
@Getter
@AllArgsConstructor
public class User {
    /**
     * The ID of the user.
     */
    private final int id;
    /**
     * The login of the user.
     */
    private final String login;
    /**
     * The privilege role of the user.
     */
    private final UserPrivilegeRole userPrivilegeRole;
    /**
     * The status value of the user.
     */
    private final float statusValue;
    /**
     * Indicates whether the user is banned or not (getter: {@code isBanned()}).
     */
    private final boolean isBanned;
}
