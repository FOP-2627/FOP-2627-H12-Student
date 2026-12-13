package h12;

import h12.DataModel.Exam;
import h12.DataModel.Module;
import h12.DataModel.Student;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;

import java.util.ArrayList;
import java.util.List;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.assertEquals;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.call;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

@TestForSubmission
public class PublishGradePublicTests {

    private static final String PUBLISH_GRADE = "StudyOffice.publishGrade(Student, Exam, float)";

    /**
     * The grade of an exam whose grade has not been published yet (Exam.grade is a primitive float).
     */
    private static final float UNPUBLISHED = 0.0f;

    /**
     * How the student and the exam are related before publishGrade is invoked. In all cases, the student and the exam
     * are related on at least one side, so the grade has to be published.
     */
    private enum Relation {
        BOTH(true, "the exam is one of the student's exams and the student is registered in the exam"),
        EXAMS_ONLY(true, "the exam is one of the student's exams, no student is registered in the exam"),
        EXAMS_AND_OTHER_STUDENT(true, "the exam is one of the student's exams, but another student is registered in the exam"),
        STUDENT_ONLY(false, "the student is registered in the exam, but the exam is not one of the student's exams");

        private final boolean examOfStudent;
        private final String description;

        Relation(boolean examOfStudent, String description) {
            this.examOfStudent = examOfStudent;
            this.description = description;
        }
    }

    @Tag("H12.3.1")
    @Test
    public void testGradeIsSet() {
        record Case(Relation relation, float grade) {}

        List<Case> cases = List.of(new Case(Relation.BOTH, 1.3f), new Case(Relation.EXAMS_ONLY, 2.7f),
            new Case(Relation.EXAMS_AND_OTHER_STUDENT, 2.3f), new Case(Relation.STUDENT_ONLY, 3.3f),
            new Case(Relation.BOTH, 5.0f));
        for (Case testCase : cases) {
            Module oceanography = new Module("Oceanography", 6, new ArrayList<>());
            Student student = new Student("Mateo Rossi", 4412433, new ArrayList<>());
            Student otherStudent = new Student("Freya Lindqvist", 4412901, new ArrayList<>());
            student.enrollIn(oceanography);
            otherStudent.enrollIn(oceanography);
            Exam exam = new Exam("Oceanography Exam", UNPUBLISHED, oceanography);
            if (testCase.relation().examOfStudent) {
                student.getExams().add(exam);
            }
            Student registeredStudent = switch (testCase.relation()) {
                case BOTH, STUDENT_ONLY -> student;
                case EXAMS_ONLY -> null;
                case EXAMS_AND_OTHER_STUDENT -> otherStudent;
            };
            exam.setStudent(registeredStudent);

            PeliCaN database = new PeliCaN();
            database.getStudents().addAll(List.of(student, otherStudent));
            database.getModules().add(oceanography);
            database.getExams().add(exam);

            float grade = testCase.grade();
            Context context = contextBuilder()
                .add("student", PublicTestUtils.describeWithExams(student))
                .add("other student", PublicTestUtils.describeWithExams(otherStudent))
                .add("exam", PublicTestUtils.describe(exam))
                .add("student registered in the exam", PublicTestUtils.describe(exam.getStudent()))
                .add("relation", testCase.relation().description)
                .add("invocation", "publishGrade(student, exam, %sf)".formatted(grade))
                .build();
            call(() -> new StudyOffice(database).publishGrade(student, exam, grade), context, r ->
                "An exception occurred while invoking " + PUBLISH_GRADE);
            assertEquals(grade, exam.getGrade(), context, r ->
                "The grade of the exam is not the published grade after invoking " + PUBLISH_GRADE);
        }
    }
}
