package h12;

import h12.DataModel.Module;
import h12.DataModel.StudyProgram;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSetTest;

import java.util.List;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

@TestForSubmission
public class ModulesOfPublicTests {

    private static final String METHOD = "PeliCaN.modulesOf(StudyProgram)";

    @Tag("H12.1.2")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.1/H12.1.2-public.json")
    public void testModulesOf(JsonParameterSet params) {
        PublicPeliCaNFixture fixture = PublicPeliCaNFixture.of(params);

        for (int i = 0; i < fixture.studyPrograms().size(); i++) {
            StudyProgram studyProgram = fixture.studyPrograms().get(i);
            List<Module> expected = fixture.studyProgramModules().get(i);

            Context context = contextBuilder()
                .add("database", params.getString("description"))
                .add("modules of the database", fixture.modules().stream().map(PublicTestUtils::describe).toList())
                .add("study program", studyProgram.getName())
                .add("modules of the study program", expected.stream().map(PublicTestUtils::describe).toList())
                .build();
            List<Module> actual = PublicTestUtils.collect(() -> fixture.database().modulesOf(studyProgram), context, METHOD,
                expected.size() + 1);
            PublicTestUtils.assertSameElementsIgnoringOrder(expected, actual, PublicTestUtils::describe, context,
                METHOD + " did not return exactly the modules of the study program");
        }
    }
}
