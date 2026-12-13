package h12;

import com.fasterxml.jackson.databind.JsonNode;
import h12.DataModel.Student;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSetTest;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.callObject;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

/**
 * Public tests for {@link PeliCaN#averageGrade(Student)}. {@link PeliCaN#examsOf(Student)} is replaced by a correct
 * implementation, so that these tests do not depend on the submitted implementation of it.
 */
@TestForSubmission
public class AverageGradePublicTests {

    /**
     * The grades are floats, so summing them up as floats instead of doubles is fine as well.
     */
    private static final double TOLERANCE = 1e-4;

    private static final String METHOD = "PeliCaN.averageGrade(Student)";

    @Tag("H12.2.4")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.2/H12.2.4-averageGrade-public.json")
    public void testAverageGrade(JsonParameterSet params) {
        PublicPeliCaNFixture fixture = PublicPeliCaNFixture.of(params);
        PeliCaN database = fixture.databaseWithFixtureExamsOf();

        for (JsonNode entry : params.getRootNode().get("expected")) {
            Student student = fixture.students().get(entry.get("student").asInt());
            double expected = entry.get("average").asDouble();

            Context context = contextBuilder()
                .add("database", params.getString("description"))
                .add("students", fixture.describeStudentsWithExams())
                .add("student", PublicTestUtils.describeWithExams(student))
                .add("note", "PeliCaN.examsOf(Student) is replaced by a correct implementation in this test")
                .build();
            double actual = callObject(() -> database.averageGrade(student), context, r ->
                "An exception occurred while invoking " + METHOD);
            PublicTestUtils.assertClose(expected, actual, TOLERANCE, context,
                METHOD + " did not return the arithmetic mean of the grades of the student");
        }
    }
}
