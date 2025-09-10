package algorithms.sort;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import org.springframework.context.annotation.Profile;

import java.util.concurrent.TimeUnit;

@Profile("jfr") // 启用GC profiler
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@State(Scope.Thread)
@Fork(1)
@Warmup(iterations = 3, time = 2)
@Measurement(iterations = 5, time = 2)
public class SortingBenchmark {

    @Param({"100000"})
    private int size;

    private int[] randomData;
    private int[] partSortedData;
    private int[] sortedData;
    private int[] reverseSortedData;
    private int[] repeatedData;

    @Setup(Level.Trial)
    public void setup() {
        randomData = TestUtil.randomArray(size);
        partSortedData = TestUtil.partSortedArray(size);
        sortedData = TestUtil.sortedArray(size);
        reverseSortedData = TestUtil.reverseSortedArray(size);
        repeatedData = TestUtil.repeatedArray(size);
    }

    @Benchmark
    public void systemSortRandom(Blackhole blackhole) {
        int[] copy = randomData.clone();
        new SystemSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void timSortRandom(Blackhole blackhole) {
        int[] copy = randomData.clone();
        new TimSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickSortRandom(Blackhole blackhole) {
        int[] copy = randomData.clone();
        new QuickSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickBentleyMcIlroySortRandom(Blackhole blackhole) {
        int[] copy = randomData.clone();
        new QuickBentleyMcIlroySort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void mergeSortRandom(Blackhole blackhole) {
        int[] copy = randomData.clone();
        new MergeSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void systemSortPartSorted(Blackhole blackhole) {
        int[] copy = partSortedData.clone();
        new SystemSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void timSortPartSorted(Blackhole blackhole) {
        int[] copy = partSortedData.clone();
        new TimSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickSortPartSorted(Blackhole blackhole) {
        int[] copy = partSortedData.clone();
        new QuickSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickBentleyMcIlroySortPartSorted(Blackhole blackhole) {
        int[] copy = partSortedData.clone();
        new QuickBentleyMcIlroySort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void mergeSortPartSorted(Blackhole blackhole) {
        int[] copy = partSortedData.clone();
        new MergeSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void systemSortSorted(Blackhole blackhole) {
        int[] copy = sortedData.clone();
        new SystemSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void timSortSorted(Blackhole blackhole) {
        int[] copy = sortedData.clone();
        new TimSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickSortSorted(Blackhole blackhole) {
        int[] copy = sortedData.clone();
        new QuickSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickBentleyMcIlroySortSorted(Blackhole blackhole) {
        int[] copy = sortedData.clone();
        new QuickBentleyMcIlroySort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void mergeSortSorted(Blackhole blackhole) {
        int[] copy = sortedData.clone();
        new MergeSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void systemSortReverseSorted(Blackhole blackhole) {
        int[] copy = reverseSortedData.clone();
        new SystemSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void timSortReverseSorted(Blackhole blackhole) {
        int[] copy = reverseSortedData.clone();
        new TimSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickSortReverseSorted(Blackhole blackhole) {
        int[] copy = reverseSortedData.clone();
        new QuickSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickBentleyMcIlroySortReverseSorted(Blackhole blackhole) {
        int[] copy = reverseSortedData.clone();
        new QuickBentleyMcIlroySort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void mergeSortReverseSorted(Blackhole blackhole) {
        int[] copy = reverseSortedData.clone();
        new MergeSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void systemSortRepeated(Blackhole blackhole) {
        int[] copy = repeatedData.clone();
        new SystemSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void timSortRepeated(Blackhole blackhole) {
        int[] copy = repeatedData.clone();
        new TimSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickSortRepeated(Blackhole blackhole) {
        int[] copy = repeatedData.clone();
        new QuickSort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void quickBentleyMcIlroySortRepeated(Blackhole blackhole) {
        int[] copy = repeatedData.clone();
        new QuickBentleyMcIlroySort().sort(copy);
        blackhole.consume(copy);
    }

    @Benchmark
    public void mergeSortRepeated(Blackhole blackhole) {
        int[] copy = repeatedData.clone();
        new MergeSort().sort(copy);
        blackhole.consume(copy);
    }
}
