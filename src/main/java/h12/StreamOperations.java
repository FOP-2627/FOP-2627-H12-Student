package h12;

import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.Student;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.Spliterators;
import java.util.Iterator;
import java.util.function.BiFunction;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;

public final class StreamOperations {
    @DoNotTouch
    private StreamOperations() {
    }

    /**
     * Combines elements with the same position until either stream ends.
     * 
     * @param first    the first stream
     * @param second   the second stream
     * @param combiner a function which combines elements of both streams
     * @return a combined stream
     * @param <A> element type of the first stream
     * @param <B> element type of the second stream
     * @param <R> element type of the combined stream
     */
    @StudentImplementationRequired("H12.2.3")
    public static <A, B, R> Stream<R> zip(
            Stream<A> first,
            Stream<B> second,
            BiFunction<? super A, ? super B, ? extends R> combiner) {
        return Student.crash("H12.2.3 - Remove if implemented");
    }

    /**
     * Combines streams using an iterator.
     * 
     * @param first  the first stream
     * @param second the second stream
     * @param zipped the iterator which is used to combine both streams
     * @return a combined stream
     * @param <A> element type of the first stream
     * @param <B> element type of the second stream
     * @param <R> element type of the combined stream
     */
    @DoNotTouch
    private static <A, B, R> @NotNull Stream<R> combineWithIterator(Stream<A> first, Stream<B> second,
            Iterator<R> zipped) {
        return StreamSupport.stream(
                Spliterators.spliteratorUnknownSize(zipped, 0), false).onClose(first::close).onClose(second::close);
    }
}
