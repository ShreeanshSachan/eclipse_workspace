package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Stream;

public class Streamss {

    public static void main(String[] args) {

        // List is a Collection that stores ordered elements
        // Here we are creating a fixed-size List of Integers
        List<Integer> values = Arrays.asList(1, 2, 3, 4, 5, 6);

        /*
         * ===================== STREAM =====================
         * A Stream represents a sequence of elements from a source
         * (like Collection, Array, I/O channel, etc.)
         *
         * Important properties of Stream:
         * 1. Stream does NOT store data
         * 2. Stream does NOT modify the original data source
         * 3. Stream supports functional-style operations
         * 4. Stream can be consumed ONLY ONCE
         */

        // stream() creates an object of Stream interface
        // This is an intermediate representation of the data
        Stream s = values.stream();   // raw Stream (not recommended, but used here for learning)

        /*
         * ===================== FUNCTION INTERFACE =====================
         * Function<T, R> is a functional interface
         *
         * Purpose:
         * Takes one input of type T
         * Returns one output of type R
         *
         * Abstract method:
         * R apply(T t)
         *
         * Here:
         * T = Integer (input)
         * R = Integer (output)
         *
         * Logic:
         * Squares each number in the stream
         */
        Function<Integer, Integer> f = new Function<Integer, Integer>() {

            @Override
            public Integer apply(Integer t) {
                return t * t;   // square of the number
            }
        };

        /*
         * map() is an INTERMEDIATE OPERATION
         *
         * Purpose:
         * Transforms each element of the stream
         * using the given Function
         *
         * Input Stream : 1, 2, 3, 4, 5, 6
         * Output Stream: 1, 4, 9, 16, 25, 36
         */
        Stream s1 = s.map(f);

        /*
         * forEach() is a TERMINAL OPERATION
         *
         * Purpose:
         * Consumes the stream and performs an action on each element
         *
         * Once this is executed:
         * The stream is CLOSED and cannot be reused
         */
        s1.forEach(System.out::println);

        /*
         * ===================== BINARYOPERATOR =====================
         * BinaryOperator<T> is a functional interface
         *
         * Purpose:
         * Takes TWO inputs of the SAME type
         * Returns ONE output of the SAME type
         *
         * Abstract method:
         * T apply(T t1, T t2)
         *
         * Here:
         * Used to ADD two integers
         */
        BinaryOperator<Integer> b = new BinaryOperator<Integer>() {

            @Override
            public Integer apply(Integer t, Integer u) {
                return t + u;   // addition logic
            }
        };

        /*
         * Since a Stream cannot be reused after a terminal operation,
         * we create a NEW stream from the collection.
         *
         * map() again squares the elements
         */
        Stream<Integer> s2 = values.stream().map(f);

        /*
         * reduce() is a TERMINAL OPERATION
         *
         * Purpose:
         * Combines all elements of the stream into a single result
         *
         * Parameters:
         * 1. Identity value (0) → initial value
         * 2. BinaryOperator → logic to combine elements
         *
         * Calculation:
         * 0 + 1 + 4 + 9 + 16 + 25 + 36 = 91
         */
        System.out.println(s2.reduce(0, b));
    }
}
