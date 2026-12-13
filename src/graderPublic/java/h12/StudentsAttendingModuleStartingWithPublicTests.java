package h12;

import com.fasterxml.jackson.databind.JsonNode;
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
public class StudentsAttendingModuleStartingWithPublicTests {

    private static final String METHOD = "PeliCaN.studentsAttendingModuleStartingWith(String)";

    @Tag("H12.2.1")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.2/H12.2.1-public.json")
    public void testPrefix(JsonParameterSet params) {
        PublicPeliCaNFixture fixture = PublicPeliCaNFixture.of(params);

        for (JsonNode query : params.getRootNode().get("queries")) {
            String prefix = query.get("prefix").asText();
            List<Student> expected = fixture.students(query.get("expected"));

            Context context = contextBuilder()
                .add("database", params.getString("description"))
                .add("students", fixture.describeStudentsWithModules())
                .add("prefix", prefix)
                .build();
            List<Student> actual = PublicTestUtils.collect(() -> fixture.database().studentsAttendingModuleStartingWith(prefix),
                context, METHOD, expected.size() + 1);
            PublicTestUtils.assertSameElementsIgnoringOrder(expected, actual, PublicTestUtils::describe, context,
                METHOD + " did not return exactly the students attending a module whose name starts with the prefix");
        }
    }
}
