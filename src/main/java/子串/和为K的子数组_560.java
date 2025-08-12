package 子串;

import java.util.Arrays;
import java.util.HashMap;

public class 和为K的子数组_560 {

    public static void main(String[] args) {
        int[] nums = {4,1,2,3,0,6,2};
        System.out.println(new 和为K的子数组_560().subarraySum(nums, 6));
    }

    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int sum = 0;
        // Key: 前缀和, Value: 该前缀和出现的次数
        HashMap<Integer, Integer> map = new HashMap<>();
        // 初始化，和为0的前缀和出现1次（空数组）
        map.put(0, 1);

        for (int num : nums) {
            sum += num;
            // 检查是否存在 pre[j] = sum - k
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }
            // 将当前的前缀和存入map
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

}
