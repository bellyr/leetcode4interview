package 普通数组;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class 合并区间_56 {

    public static void main(String[] args) {

        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        int[][] ans = new 合并区间_56().merge(intervals);
        for (int i = 0; i < ans.length; i++) {
            System.out.println(ans[i][0] + " " + ans[i][1]);
        }
    }


    public int[][] merge(int[][] intervals) {

        // 步骤 1: 处理边界情况
        // 如果输入的数组是 null，或者里面连一个区间都没有，那么根本没有东西可以合并，直接返回原数组。
        if (intervals == null || intervals.length == 0) {
            return intervals;
        }

        // 步骤 2: 排序
        // 这是整个算法能顺利进行的前提。我们必须对所有区间按照“起始点”进行升序排序。
        // (a, b) -> Integer.compare(a[0], b[0]) 的意思是，比较两个区间 a 和 b 的起始点 a[0] 和 b[0]。
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // 步骤 3: 准备一个动态列表用于存放合并后的结果
        // 因为我们无法预知合并后会剩下多少个区间，所以使用 ArrayList 最为方便。
        List<int[]> mergedList = new ArrayList<>();

        // 首先，将排序后的第一个区间直接放入结果列表，作为合并的起点。
        mergedList.add(intervals[0]);

        // 步骤 4: 遍历所有区间，执行合并逻辑
        // 从第二个区间（索引为 1）开始，逐个与结果列表中的最后一个区间进行比较。
        for (int i = 1; i < intervals.length; i++) {
            // 获取当前要处理的区间
            int[] currentInterval = intervals[i];

            // 获取结果列表中已经合并好的最后一个区间
            int[] lastMerged = mergedList.get(mergedList.size() - 1);

            // 步骤 5: 核心判断：是否重叠？
            // 如果当前区间的起始点 小于或等于 已合并的最后一个区间的结束点，说明它们有交集。
            if (currentInterval[0] <= lastMerged[1]) {
                // 情况一：重叠了，执行合并操作。
                // 更新最后一个合并区间的结束点，使其能“吞下”当前区间。
                // 新的结束点取两者结束点中的较大值。
                lastMerged[1] = Math.max(lastMerged[1], currentInterval[1]);
            } else {
                // 情况二：不重叠。
                // 直接将当前区间作为一个新的待合并区间，加入结果列表。
                mergedList.add(currentInterval);
            }
        }

        // 步骤 6: 将 ArrayList 转换回题目要求的 int[][] 格式并返回。
        return mergedList.toArray(new int[mergedList.size()][]);
    }
}
