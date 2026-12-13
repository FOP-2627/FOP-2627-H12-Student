package h12.DataModel;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.util.List;

/**
 * Represents a course module, including its credit value and associated
 * {@link Lecture lectures}.
 */
@DoNotTouch
public class Module {
    private String name;
    private int credits;
    private List<Lecture> lectures;

    /**
     * Creates a module with its name, credits, and lectures.
     *
     * @param name the module name
     * @param credits the module's credit value
     * @param lectures the lectures associated with the module
     */
    public Module(String name, int credits, List<Lecture> lectures) {
        this.name = name;
        this.credits = credits;
        this.lectures = lectures;
    }

    /** @return the module name */
    public String getName() {
        return name;
    }

    /** @return the module's credit value */
    public int getCredits() {
        return credits;
    }

    /** @return the list of lectures associated with this module */
    public List<Lecture> getLectures() {
        return lectures;
    }
}
