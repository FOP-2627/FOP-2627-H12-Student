package h12;

import h12.DataModel.Lecturer;
import h12.DataModel.Exam;
import h12.DataModel.Module;
import h12.DataModel.Student;
import h12.DataModel.StudyProgram;
import h12.DataModel.Lecture;

import java.util.ArrayList;
import java.util.List;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Main entry point in executing the program.
 */
public class Main {

    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        PeliCaN database = createExampleDatabase();

        // TODO: your testing code goes here :)
    }

    @DoNotTouch 
    private static PeliCaN createExampleDatabase() {
        PeliCaN database = new PeliCaN();
        Lecturer lecturer = new Lecturer("Dr. Ada Lovelace", "ada@example.org");

        Module programming = new Module("Programming", 8, new ArrayList<>());
        Module linearAlgebra = new Module("Linear Algebra", 5, new ArrayList<>());
        StudyProgram computerScience = new StudyProgram(
                "Computer Science", List.of(programming, linearAlgebra));

        Lecture programmingLecture = new Lecture("Programming Lecture", programming, lecturer, 2);
        Lecture algebraLecture = new Lecture("Linear Algebra Lecture", linearAlgebra, lecturer, 2);
        programming.getLectures().add(programmingLecture);
        linearAlgebra.getLectures().add(algebraLecture);

        Student alice = new Student("Alice", 1001, new ArrayList<>());
        Student bob = new Student("Bob", 1002, new ArrayList<>());
        alice.enrollIn(programming);
        bob.enrollIn(linearAlgebra);

        Exam algorithms = new Exam("Programming Exam", 2.0f, programming);
        Exam algebra = new Exam("Algebra Exam", 1.7f, linearAlgebra);
        alice.addExam(algorithms);
        bob.addExam(algebra);

        database.getStudents().addAll(List.of(alice, bob));
        database.getModules().addAll(List.of(programming, linearAlgebra));
        database.getLecturers().add(lecturer);
        database.getExams().addAll(List.of(algorithms, algebra));
        database.getLectures().addAll(List.of(programmingLecture, algebraLecture));
        database.getStudyPrograms().add(computerScience);
        return database;
    }
}
