package by.youranimelist.bean;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * The UserPrivilegeRole enum represents the privilege roles that a user can have.
 */
@Getter
@RequiredArgsConstructor
public enum UserPrivilegeRole {
    VISITOR("Visitor"),
    USER("User"),
    ADMINISTRATOR("Administrator");

    private final String name;
}
