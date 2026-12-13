package h12;

import h12.DataModel.Exam;
import h12.DataModel.Module;
import h12.DataModel.Student;
import org.tudalgo.algoutils.tutor.general.assertions.Assertions2;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.assertions.actual.Actual;
import org.tudalgo.algoutils.tutor.general.assertions.expected.Expected;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.assertNotNull;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.callObject;

public final class PublicTestUtils {

    private PublicTestUtils() {}

    // ---------------------------------------------------------------------------------------------------------------
    // descriptions (the data model classes do not override toString)
    // ---------------------------------------------------------------------------------------------------------------

    public static String describe(Student student) {
        return student == null ? "null" : "%s (matnr %d)".formatted(student.getName(), student.getMatnr());
    }

    public static String describe(Module module) {
        return module == null ? "null" : module.getName();
    }

    public static String describe(Exam exam) {
        return exam == null ? "null" : "%s (grade %s)".formatted(exam.getName(), exam.getGrade());
    }

    public static String describeWithModules(Student student) {
        return "%s, modules: %s".formatted(describe(student),
            student.getModules().stream().map(PublicTestUtils::describe).toList());
    }

    public static String describeWithExams(Student student) {
        return "%s, exams: %s".formatted(describe(student),
            student.getExams().stream().map(PublicTestUtils::describe).toList());
    }

    // ---------------------------------------------------------------------------------------------------------------
    // assertions
    // ---------------------------------------------------------------------------------------------------------------

    /**
     * Invokes a method returning a stream and collects at most {@code maxSize} elements of the stream, so that an
     * infinite stream fails the comparison with the expected elements instead of running into the timeout. Callers
     * pass the number of expected elements plus one: a correct stream is collected completely, a stream with too many
     * elements shows (some of) its superfluous elements.
     *
     * @param invocation the invocation of the tested method
     * @param context    the context of the test
     * @param method     the tested method, used in failure messages
     * @param maxSize    the maximum number of collected elements
     * @return the first (at most {@code maxSize}) elements of the stream
     */
    public static <T> List<T> collect(Supplier<Stream<T>> invocation, Context context, String method, long maxSize) {
        Stream<T> stream = callObject(invocation::get, context, r -> "An exception occurred while invoking " + method);
        assertNotNull(stream, context, r -> method + " returned null instead of a stream");
        return callObject(() -> stream.limit(maxSize).toList(), context, r ->
            "An exception occurred while processing the stream returned by " + method);
    }

    /**
     * Asserts that both lists contain the same objects (compared by identity) with the same multiplicity,
     * the order of the elements is not relevant.
     */
    public static <T> void assertSameElementsIgnoringOrder(List<? extends T> expected, List<? extends T> actual,
                                                           Function<? super T, String> describer, Context context,
                                                           String message) {
        if (!sameElements(expected, actual, new IdentityHashMap<>())) {
            fail(expected.stream().map(describer).toList(), actual.stream().map(describer).toList(), context, message);
        }
    }

    /**
     * Asserts that both lists contain equal elements with the same multiplicity, the order of the elements is not
     * relevant.
     */
    public static void assertEqualElementsIgnoringOrder(List<String> expected, List<String> actual, Context context,
                                                         String message) {
        if (!sameElements(expected, actual, new HashMap<>())) {
            fail(expected, actual, context, message);
        }
    }

    public static void assertClose(double expected, double actual, double tolerance, Context context, String message) {
        if (!(Math.abs(expected - actual) <= tolerance)) {
            fail(expected, actual, context, message);
        }
    }

    public static void fail(Object expected, Object actual, Context context, String message) {
        Assertions2.fail(Expected.of(expected), Actual.of(actual, false), context, r -> message);
    }

    private static boolean sameElements(List<?> expected, List<?> actual, Map<Object, Integer> counts) {
        if (expected.size() != actual.size()) {
            return false;
        }
        expected.forEach(element -> counts.merge(element, 1, Integer::sum));
        for (Object element : actual) {
            int count = counts.getOrDefault(element, 0);
            if (count == 0) {
                return false;
            }
            counts.put(element, count - 1);
        }
        return true;
    }
}
