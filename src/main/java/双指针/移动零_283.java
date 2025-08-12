package 双指针;

public class 移动零_283 {

    public static void main(String[] args) {
        int[] nums = {1,2,0,3,12};
        moveZeroes(nums);
    }
    public static void moveZeroes(int[] nums) {

        if (nums == null || nums.length <= 1){
            return;
        }

        int x = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[x];
                nums[x] = temp;
                x++;

            }
            
        }

    }
}
