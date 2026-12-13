package h12.DataModel;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.util.List;

/**
 * Represents a student identified by a matriculation number, together with the
 * modules they attend and the exams they have taken.
 */
@DoNotTouch
public class Student {
    private final String name;
    private final int matnr;
    private final List<Exam> exams;
    private final List<Module> modules;

    /**
     * Creates a student and initializes their exam list. A {@code null} exam
     * list is replaced with an empty list; the module list always starts empty.
     *
     * @param name the student's name
     * @param matnr the student's matriculation number
     * @param exams the student's exams, or {@code null} for no exams
     */
    public Student(String name, int matnr, List<Exam> exams) {
        this.name = name;
        this.matnr = matnr;
        this.exams = exams == null ? new java.util.ArrayList<>() : exams;
        this.modules = new java.util.ArrayList<>();
    }

    /** @return the student's name */
    public String getName() {
        return name;
    }

    /** @return the student's matriculation number */
    public int getMatnr() {
        return matnr;
    }

    /** @return the mutable list of exams taken by the student */
    public List<Exam> getExams() {
        return exams;
    }

    /** @return the mutable list of modules the student attends */
    public List<Module> getModules() {
        return modules;
    }

    /**
     * Enrolls the student in a module unless it is {@code null} or already
     * present in the student's module list.
     *
     * @param module the module to attend
     */
    public void enrollIn(Module module) {
        if (module != null && !modules.contains(module)) {
            modules.add(module);
        }
    }

    /**
     * Adds an exam unless it is {@code null} or already present, and associates
     * the exam with this student.
     *
     * @param exam the exam taken by the student
     */
    public void addExam(Exam exam) {
        if (exam != null && !exams.contains(exam)) {
            exams.add(exam);
            exam.setStudent(this);
        }
    }
}
