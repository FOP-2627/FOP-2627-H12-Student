package h12;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSetTest;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.assertEquals;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.callObject;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

@TestForSubmission
public class CountLecturesPublicTests {

    @Tag("H12.1.1")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.1/H12.1.1-public.json")
    public void testCountLectures(JsonParameterSet params) {
        PublicPeliCaNFixture fixture = PublicPeliCaNFixture.of(params);
        long expected = params.getLong("expected");

        Context context = contextBuilder()
            .add("database", params.getString("description"))
            .add("lectures", fixture.lectures().stream().map(lecture -> lecture.getName()).toList())
            .add("number of modules", fixture.modules().size())
            .add("number of students", fixture.students().size())
            .build();
        long actual = callObject(() -> fixture.database().countLectures(), context, r ->
            "An exception occurred while invoking PeliCaN.countLectures()");
        assertEquals(expected, actual, context, r -> "PeliCaN.countLectures() did not return the number of lectures");
    }
}
