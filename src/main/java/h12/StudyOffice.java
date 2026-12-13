package h12;

import h12.DataModel.Exam;
import h12.DataModel.Student;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.ArrayList;

public class StudyOffice {
    private final PeliCaN database;

    /**
     * constructs a new study office
     * @param database the underlying database
     */
    @DoNotTouch 
    public StudyOffice(PeliCaN database) {
        this.database = database;
    }

    /**
     * publishes a grade for a student
     * @param student the student who took the exam
     * @param exam the exam taken by the student
     * @param grade the accomplished grade
     */
    @StudentImplementationRequired("H12.3.1")
    public void publishGrade(Student student, Exam exam, float grade) {
        org.tudalgo.algoutils.student.Student.crash("H12.3.1 - Remove if implemented");
    }

    /**
     * enrolls a student
     * @param name the name of the student
     * @return an object representing the student in the database
     */
    @StudentImplementationRequired("H12.3.2")
    public Student enrollStudent(String name) {
        return org.tudalgo.algoutils.student.Student.crash("H12.3.2 - Remove if implemented");
    }
}
