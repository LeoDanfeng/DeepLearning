package algorithms.dp;

public class FindNumberOfLIS {
    public int findNumberOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int n = nums.length;
        // lengths[i] 表示以 nums[i] 结尾的最长递增子序列的长度
        int[] lengths = new int[n];
        // counts[i] 表示以 nums[i] 结尾的最长递增子序列的个数
        int[] counts = new int[n];

        // 初始化
        for (int i = 0; i < n; i++) {
            lengths[i] = 1;
            counts[i] = 1;
        }

        int maxLength = 1;

        // 动态规划计算每个位置的最长递增子序列长度和个数
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (lengths[j] + 1 > lengths[i]) {
                        // 找到了更长的递增子序列
                        lengths[i] = lengths[j] + 1;
                        counts[i] = counts[j];
                    } else if (lengths[j] + 1 == lengths[i]) {
                        // 找到了相同长度的递增子序列，累加个数
                        counts[i] += counts[j];
                    }
                }
            }
            maxLength = Math.max(maxLength, lengths[i]);
        }

        // 计算最长递增子序列的总个数
        int result = 0;
        for (int i = 0; i < n; i++) {
            if (lengths[i] == maxLength) {
                result += counts[i];
            }
        }
        return result;
    }


    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1, 2, 3, 1, 2, 3};
        System.out.println(new FindNumberOfLIS().findNumberOfLIS(nums));

        // 添加一个更简单的测试用例
        int[] nums2 = {1, 3, 5, 4, 7};
        System.out.println(new FindNumberOfLIS().findNumberOfLIS(nums2)); // 应该输出2 ((1,3,5,7) 和 (1,3,4,7))

        // 再添加一个测试用例
        int[] nums3 = {2, 2, 2, 2, 2};
        System.out.println(new FindNumberOfLIS().findNumberOfLIS(nums3)); // 应该输出5 (每个单独元素)

        int[] nums4 = {1, 2, 4, 3, 5, 4, 7, 2};
        System.out.println(new FindNumberOfLIS().findNumberOfLIS(nums4));
    }
}
