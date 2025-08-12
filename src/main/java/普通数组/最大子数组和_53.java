package 普通数组;

public class 最大子数组和_53 {

    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(new 最大子数组和_53().maxSubArray(nums));
    }


    public int maxSubArray(int[] nums) {

        if (nums.length < 1) return 0;

        int max = nums[0],currentDp = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (currentDp < 0) {
                currentDp = nums[i];
            } else {
                currentDp = nums[i] + currentDp;
            }
            max = Math.max(currentDp, max);
        }


        return max;
    }
}
