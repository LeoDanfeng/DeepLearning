package struct.other;

import java.util.BitSet;
import java.util.List;
import java.util.function.Function;

public class MyBloomFilter {

    private final BitSet bitSet;
    private final List<Function<String, Integer>> hashFunctions;
    private final int bitSetSize;

    public MyBloomFilter(int expectedElements, double falsePositiveRate) {
        // 计算位数组大小 m = -(n * ln(p)) / (ln(2)^2)
        this.bitSetSize = (int) Math.ceil(-expectedElements * Math.log(falsePositiveRate) / (Math.log(2) * Math.log(2)));

        // 计算哈希函数数量 k = (m/n) * ln(2)
        int hashFunctionCount = (int) Math.ceil((bitSetSize * Math.log(2)) / expectedElements);

        this.bitSet = new BitSet(bitSetSize);
        this.hashFunctions = generateHashFunctions(hashFunctionCount);
    }

    public MyBloomFilter(List<Function<String, Integer>> hashFunctions, int bitSetSize) {
        this.bitSet = new BitSet(bitSetSize);
        this.hashFunctions = hashFunctions;
        this.bitSetSize = bitSetSize;
    }

    // 生成多个哈希函数
    private List<Function<String, Integer>> generateHashFunctions(int count) {
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> (Function<String, Integer>) key -> {
                    int hash = 0;
                    for (int j = 0; j < key.length(); j++) {
                        hash = (hash * 31 + key.charAt(j)) % bitSetSize;
                    }
                    // 使用双重哈希生成不同的哈希函数
                    int hash1 = key.hashCode();
                    int hash2 = key.hashCode() * 31;
                    return Math.abs((hash1 + i * hash2) % bitSetSize);
                })
                .collect(java.util.stream.Collectors.toList());
    }

    public void add(String key) {
        for (Function<String, Integer> hashFunction : hashFunctions) {
            bitSet.set(Math.abs(hashFunction.apply(key)) % bitSetSize);
        }
    }

    public boolean contains(String key) {
        for (Function<String, Integer> hashFunction : hashFunctions) {
            if (!bitSet.get(Math.abs(hashFunction.apply(key)) % bitSetSize)) {
                return false;
            }
        }
        return true;
    }

    // 获取当前误判率
    public double getFalsePositiveRate(int insertedElements) {
        // (1 - e^(-kn/m))^k
        double exponent = -(hashFunctions.size() * insertedElements) / (double) bitSetSize;
        return Math.pow(1 - Math.exp(exponent), hashFunctions.size());
    }
}
