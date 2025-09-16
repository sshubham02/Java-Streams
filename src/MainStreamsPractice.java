import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class MainStreamsPractice {

    public static void main(String[] args) {
        streamOfFibonacciIterate();
        streamOfFibonacciGenerate();
        streamsOfUuids();
    }

    // -------------------- STREAM CREATION --------------------

    // Q1: Generate the first 20 Fibonacci numbers using Stream.iterate.
    private static void streamOfFibonacciIterate(){
        List<Integer> list = Stream.iterate(new int[]{0,1},f->new int[]{f[1],f[0]+f[1]}).map(f->f[0]).limit(20).toList();
        System.out.println("First 20 Fibonacci numbers using Stream.iterate: " +list);
    }

    // Q1: Generate the first 20 Fibonacci numbers using Stream.iterate.
    private static void streamOfFibonacciGenerate(){

        Supplier<int[]> supplier = new Supplier<int[]>() {
            private int a=0,b=1;
            @Override
            public int[] get() {
                int[] result = {a,b};
                int next = a+b;
                a=b;
                b=next;
                return result;
            }
        };

        List<Integer> list = Stream.generate(supplier).map(f->f[0]).limit(20).toList();
        System.out.println("First 20 Fibonacci numbers using Stream.generate: " +list);
    }

    // Q2: Generate 10 random UUIDs using Stream.generate, collect into a List.
    private static void streamsOfUuids(){
        Supplier<String> stringSupplier = new Supplier<String>() {
            @Override
            public String get() {
                return String.valueOf(UUID.randomUUID());
            }
        };
        List<String> list = Stream.generate(stringSupplier).limit(10).toList();
        System.out.println("10 random UUIDs using Stream.generate : "+list);
    }

}
