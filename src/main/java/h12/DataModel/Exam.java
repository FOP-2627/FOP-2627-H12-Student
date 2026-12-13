package h12.DataModel;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Represents an exam for a {@link Module}, including its grade and, if assigned,
 * the {@link Student} who took it.
 */
@DoNotTouch
public class Exam {
    private final String name;
    private float grade;
    private final Module module;
    private Student student;

    /**
     * Creates an exam that is not yet associated with a student.
     *
     * @param name the exam name
     * @param grade the grade for the exam
     * @param module the module to which the exam belongs
     */
    public Exam(String name, float grade, Module module) {
        this.name = name;
        this.grade = grade;
        this.module = module;
    }

    /**
     * Creates an exam and associates it with the student who took it.
     *
     * @param name the exam name
     * @param grade the grade for the exam
     * @param module the module to which the exam belongs
     * @param student the student who took the exam
     */
    public Exam(String name, float grade, Module module, Student student) {
        this(name, grade, module);
        this.student = student;
    }

    /** @return the exam name */
    public String getName() {
        return name;
    }

    /** @return the current grade for the exam */
    public float getGrade() {
        return grade;
    }

    /**
     * Replaces the current grade.
     *
     * @param grade the new grade
     */
    public void setGrade(float grade) {
        this.grade = grade;
    }

    /** @return the module to which the exam belongs */
    public Module getModule() {
        return module;
    }

    /** @return the student who took the exam, or {@code null} if none is assigned */
    public Student getStudent() {
        return student;
    }

    /**
     * Sets or clears the student associated with this exam.
     *
     * @param student the student to associate, or {@code null} to clear the association
     */
    public void setStudent(Student student) {
        this.student = student;
    }
}
