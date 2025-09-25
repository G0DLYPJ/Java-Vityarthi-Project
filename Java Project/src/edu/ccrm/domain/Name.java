
package edu.ccrm.domain;

/**
 * An immutable value class to represent a person's name.
 * By making the class final and fields final, we ensure its instances cannot be changed.
 */
public final class Name {
    private final String firstName;
    private final String lastName;

    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
