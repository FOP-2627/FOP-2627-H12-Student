package h12;

import h12.DataModel.*;
import h12.DataModel.Module; // override java.lang.Module

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.tudalgo.algoutils.student.annotation.*;

public class PeliCaN {
    private List<Student> students = new ArrayList<>();
    private List<Module> modules = new ArrayList<>();
    private List<Lecturer> lecturers = new ArrayList<>();
    private List<Exam> exams = new ArrayList<>();
    private List<Lecture> lectures = new ArrayList<>();
    private List<StudyProgram> studyPrograms = new ArrayList<>();

    // initialize the PeliCaN with nothing, so that it can be filled with data later
    @DoNotTouch 
    public PeliCaN() {
    }

    @DoNotTouch 
    public List<Student> getStudents() {
        return students;
    }

    @DoNotTouch 
    public List<Module> getModules() {
        return modules;
    }

    @DoNotTouch 
    public List<Lecturer> getLecturers() {
        return lecturers;
    }

    @DoNotTouch 
    public List<Exam> getExams() {
        return exams;
    }

    @DoNotTouch 
    public List<Lecture> getLectures() {
        return lectures;
    }

    @DoNotTouch 
    public List<StudyProgram> getStudyPrograms() {
        return studyPrograms;
    }

    @DoNotTouch 
    public void enrollStudent(Student student) {
        if (null != student && !students.contains(student)) {
            students.add(student);
        }
    }

    /** H12.1.1: Returns the number of available events. */
    @StudentImplementationRequired("H12.1.1")
    public long countLectures() {
        return org.tudalgo.algoutils.student.Student.crash("H12.1.1 - Remove if implemented");
    }

    /** H12.1.2: Returns the modules belonging to a study program. */
    @StudentImplementationRequired("H12.1.2")
    public Stream<Module> modulesOf(StudyProgram studyProgram) {
        return org.tudalgo.algoutils.student.Student.crash("H12.1.2 - Remove if implemented");
    }

    /**
     * H12.2.1: Returns students attending a module whose name starts with the
     * prefix.
     */
    @StudentImplementationRequired("H12.2.1")
    public Stream<Student> studentsAttendingModuleStartingWith(String prefix) {
        return org.tudalgo.algoutils.student.Student.crash("H12.2.1 - Remove if implemented");
    }

    /** H12.2.2: Returns students with at least one grade in the 1.x range. */
    @StudentImplementationRequired("H12.2.2")
    public Stream<Student> studentsWithGradeInFirstRange() {
        return org.tudalgo.algoutils.student.Student.crash("H12.2.2 - Remove if implemented");
    }

    /**
     * H12.2.3: Returns a stream of student names with their matriculation numbers.
     */
    @StudentImplementationRequired("H12.2.3")
    public Stream<String> studentNamesWithMatriculationNumbers() {
        return org.tudalgo.algoutils.student.Student.crash("H12.2.3 - Remove if implemented");
    }

    /** H12.2.4: Returns the exams taken by the given student. */
    @StudentImplementationRequired("H12.2.4")
    public Stream<Exam> examsOf(Student student) {
        return org.tudalgo.algoutils.student.Student.crash("H12.2.4 - Remove if implemented");
    }

    /** H12.2.4: Calculates the arithmetic mean of a student's grades. */
    @StudentImplementationRequired("H12.2.4")
    public double averageGrade(Student student) {
        return org.tudalgo.algoutils.student.Student.crash("H12.2.4 - Remove if implemented");
    }

}
