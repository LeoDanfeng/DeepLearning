package algorithms.dp;

import edu.princeton.cs.algs4.Digraph;
import edu.princeton.cs.algs4.GabowSCC;

public class PrimeBoolean {

    /**
     * 判断一个数是否为质数(素数)
     * 时间复杂度: O(√n)
     * 空间复杂度: O(1)
     *
     * @param n 待判断的数
     * @return 如果是质数返回true，否则返回false
     */
    public static boolean isPrime(int n) {
        // 小于2的数不是质数
        if (n < 2) {
            return false;
        }

        // 2是质数
        if (n == 2) {
            return true;
        }

        // 偶数(除了2)不是质数
        if (n % 2 == 0) {
            return false;
        }

        // 只需检查到√n，且只检查奇数
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    // 测试方法
    public static void main(String[] args) {
        Digraph G = new Digraph(8);
        G.addEdge(0, 1);
        G.addEdge(1, 2);
        G.addEdge(2, 3);
        G.addEdge(3, 7);
        G.addEdge(7, 6);
        G.addEdge(6, 2);
        G.addEdge(1, 4);
        G.addEdge(4, 5);
        G.addEdge(5, 0);

        GabowSCC scc = new GabowSCC(G);
        System.out.println("强连通分量数: " + scc.count());

// 检查两个顶点是否在同一个SCC中
        if (scc.stronglyConnected(2, 6)) {
            System.out.println("顶点2和6在同一个强连通分量中");
        }

    }
}
