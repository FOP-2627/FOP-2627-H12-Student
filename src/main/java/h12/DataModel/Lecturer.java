package h12.DataModel;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Represents a lecturer who can lead lectures in the study database.
 */
@DoNotTouch
public class Lecturer {
    private String name;
    private String email;

    /**
     * Creates a lecturer with a name and email address.
     *
     * @param name the lecturer's name
     * @param email the lecturer's email address
     */
    public Lecturer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    /** @return the lecturer's name */
    public String getName() {
        return name;
    }

    /** @return the lecturer's email address */
    public String getEmail() {
        return email;
    }
}
