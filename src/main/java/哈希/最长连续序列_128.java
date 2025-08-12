package 哈希;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class 最长连续序列_128 {

    public int longestConsecutive(int[] nums) {

        Set<Integer> set = Arrays.stream(nums).boxed().collect(Collectors.toSet());

        int max = 0;

        for (int x :  set) {
            if (set.contains(x - 1)) {
                continue;
            }

            int y = x + 1;
            while (set.contains(y)) {
                y++;
            }

            max = Math.max(max, y - x);
        }



        return max;

    }
}
