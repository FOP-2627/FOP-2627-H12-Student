package h12.DataModel;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Represents a teaching event belonging to a {@link Module} and led by a
 * {@link Lecturer}.
 */
@DoNotTouch
public class Lecture {
    private String name;
    private Module module;
    private Lecturer lecturer;
    private int hours;

    /**
     * Creates a lecture with its module, lecturer, and duration.
     *
     * @param name the lecture name
     * @param module the module this lecture belongs to
     * @param lecturer the lecturer leading the lecture
     * @param hours the number of teaching hours
     */
    public Lecture(String name, Module module, Lecturer lecturer, int hours) {
        this.name = name;
        this.module = module;
        this.lecturer = lecturer;
        this.hours = hours;
    }

    /** @return the lecture name */
    public String getName() {
        return name;
    }

    /** @return the module this lecture belongs to */
    public Module getModule() {
        return module;
    }

    /** @return the lecturer leading this lecture */
    public Lecturer getLecturer() {
        return lecturer;
    }

    /** @return the number of teaching hours */
    public int getHours() {
        return hours;
    }
}
