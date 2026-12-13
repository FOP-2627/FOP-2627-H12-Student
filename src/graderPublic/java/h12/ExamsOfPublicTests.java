package h12;

import h12.DataModel.Exam;
import h12.DataModel.Student;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSetTest;

import java.util.List;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

@TestForSubmission
public class ExamsOfPublicTests {

    private static final String METHOD = "PeliCaN.examsOf(Student)";

    @Tag("H12.2.4")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.2/H12.2.4-examsOf-public.json")
    public void testExamsOf(JsonParameterSet params) {
        PublicPeliCaNFixture fixture = PublicPeliCaNFixture.of(params);

        for (int i = 0; i < fixture.students().size(); i++) {
            Student student = fixture.students().get(i);
            List<Exam> expected = fixture.studentExams().get(i);

            Context context = contextBuilder()
                .add("database", params.getString("description"))
                .add("students", fixture.describeStudentsWithExams())
                .add("student", PublicTestUtils.describe(student))
                .build();
            List<Exam> actual = PublicTestUtils.collect(() -> fixture.database().examsOf(student), context, METHOD,
                expected.size() + 1);
            PublicTestUtils.assertSameElementsIgnoringOrder(expected, actual, PublicTestUtils::describe, context,
                METHOD + " did not return exactly the exams of the student");
        }
    }
}
