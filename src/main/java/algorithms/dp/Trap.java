package algorithms.dp;

public class Trap {
    // 原有的双指针解法
    public int twoPointerTrap(int[] height) {
        int n = height.length;
        if (n < 3) return 0;
        int left = 0;
        int right = n - 1;
        int trapAmount = 0;
        while (left < right) {
            if (height[left] <= height[right]) {
                int nextR = left;
                int occupation = height[left];
                while (height[left] > height[nextR + 1]) {
                    nextR++;
                    occupation += height[nextR];
                }
                trapAmount += (nextR - left + 1) * height[left] - occupation;
                left = nextR + 1;
            } else {
                int nextL = right;
                int occupation = height[right];
                while (height[right] > height[nextL - 1]) {
                    nextL--;
                    occupation += height[nextL];
                }
                trapAmount += (right - nextL + 1) * height[right] - occupation;
                right = nextL - 1;
            }
        }
        return trapAmount;
    }

    // 新增的动态规划解法
    public int trapDynamicProgramming(int[] height) {
        int n = height.length;
        if (n < 3) return 0;

        // 定义状态：leftMax[i]表示位置i左侧的最高柱子高度
        int[] leftMax = new int[n];
        // 定义状态：rightMax[i]表示位置i右侧的最高柱子高度
        int[] rightMax = new int[n];

        // 初始化
        leftMax[0] = height[0];
        rightMax[n - 1] = height[n - 1];

        // 状态转移：从左到右计算每个位置的左侧最大高度
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        // 状态转移：从右到左计算每个位置的右侧最大高度
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        // 计算总接水量
        int trapAmount = 0;
        for (int i = 0; i < n; i++) {
            // 每个位置能接的雨水量 = min(左侧最高, 右侧最高) - 当前位置高度
            trapAmount += Math.min(leftMax[i], rightMax[i]) - height[i];
        }

        return trapAmount;
    }

    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        Trap solution = new Trap();
        System.out.println("双指针解法结果: " + solution.twoPointerTrap(height));
        System.out.println("动态规划解法结果: " + solution.trapDynamicProgramming(height));
    }
}