package h12.DataModel;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a study program and the modules included in its curriculum.
 * The program keeps its own list initialized from the modules supplied at
 * construction time.
 */
@DoNotTouch
public class StudyProgram {
    private final String name;
    private final List<Module> modules = new ArrayList<>();

    /**
     * Creates a study program and copies the supplied modules into its list.
     * If {@code modules} is {@code null}, the program starts without modules.
     *
     * @param name the study program's name
     * @param modules the initial modules, or {@code null} for an empty list
     */
    public StudyProgram(String name, List<Module> modules) {
        this.name = name;
        if (modules != null) {
            this.modules.addAll(modules);
        }
    }

    /** @return the study program's name */
    public String getName() {
        return name;
    }

    /** @return the mutable list of modules in the study program */
    public List<Module> getModules() {
        return modules;
    }
}
