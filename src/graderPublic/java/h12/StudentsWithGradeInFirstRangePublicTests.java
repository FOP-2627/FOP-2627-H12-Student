package h12;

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
public class StudentsWithGradeInFirstRangePublicTests {

    private static final String METHOD = "PeliCaN.studentsWithGradeInFirstRange()";

    @Tag("H12.2.2")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.2/H12.2.2-public.json")
    public void testFirstRange(JsonParameterSet params) {
        PublicPeliCaNFixture fixture = PublicPeliCaNFixture.of(params);
        List<Student> expected = fixture.students(params.getRootNode().get("expected"));

        Context context = contextBuilder()
            .add("database", params.getString("description"))
            .add("students", fixture.describeStudentsWithExams())
            .build();
        List<Student> actual = PublicTestUtils.collect(() -> fixture.database().studentsWithGradeInFirstRange(), context,
            METHOD, expected.size() + 1);
        PublicTestUtils.assertSameElementsIgnoringOrder(expected, actual, PublicTestUtils::describe, context,
            METHOD + " did not return exactly the students with at least one 1.x grade");
    }
}
