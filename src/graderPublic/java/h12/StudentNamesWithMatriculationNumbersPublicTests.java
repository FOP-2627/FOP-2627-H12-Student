package h12;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSetTest;

import java.util.List;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

@TestForSubmission
public class StudentNamesWithMatriculationNumbersPublicTests {

    private static final String METHOD = "PeliCaN.studentNamesWithMatriculationNumbers()";

    @Tag("H12.2.3")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.2/H12.2.3-public.json")
    public void testStudentNamesWithMatriculationNumbers(JsonParameterSet params) {
        PublicPeliCaNFixture fixture = PublicPeliCaNFixture.of(params);
        List<String> expected = params.get("expected");

        Context context = contextBuilder()
            .add("database", params.getString("description"))
            .add("students", fixture.students().stream().map(PublicTestUtils::describe).toList())
            .add("expected format", "<name> (<matriculation number>)")
            .add("note", "this test uses your implementation of StreamOperations.zip(Stream, Stream, BiFunction), "
                + "see the public tests of zip if it fails")
            .build();
        List<String> actual = PublicTestUtils.collect(() -> fixture.database().studentNamesWithMatriculationNumbers(),
            context, METHOD, expected.size() + 1);
        PublicTestUtils.assertEqualElementsIgnoringOrder(expected, actual, context,
            METHOD + " did not return one correctly formatted entry per student");
    }
}
