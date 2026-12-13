package h12;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSet;
import org.tudalgo.algoutils.tutor.general.json.JsonParameterSetTest;

import java.util.List;
import java.util.function.BiFunction;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.assertEquals;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.contextBuilder;

@TestForSubmission
public class ZipPublicTests {

    /**
     * Combiner whose results cannot be produced without invoking it.
     */
    private static final BiFunction<String, Integer, String> COMBINER = (text, number) -> text + "#" + number;

    private static final String ZIP = "StreamOperations.zip(Stream, Stream, BiFunction)";

    @Tag("H12.2.3")
    @ParameterizedTest
    @JsonParameterSetTest("/H12.2/H12.2.3-zip-public.json")
    public void testZip(JsonParameterSet params) {
        List<String> first = params.get("first");
        List<Integer> second = params.get("second");
        List<String> expected = params.get("expected");

        Context context = contextBuilder()
            .add("first stream", first)
            .add("second stream", second)
            .add("combiner", "(text, number) -> text + \"#\" + number")
            .build();
        List<String> actual = PublicTestUtils.collect(() -> StreamOperations.zip(first.stream(), second.stream(), COMBINER),
            context, ZIP, expected.size() + 1);
        assertEquals(expected, actual, context, r -> ZIP + " did not return the expected stream");
    }
}
