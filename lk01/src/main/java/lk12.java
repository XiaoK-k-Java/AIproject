public class lk12 {
    public static void main(String[] args) {
        lk12 sol = new lk12();
        // 测试示例1
        int[] nums1 = {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(sol.maxSubArray(nums1));

        // 测试示例2
        int[] nums2 = {1};
        System.out.println(sol.maxSubArray(nums2));

        // 测试示例3
        int[] nums3 = {5,4,-1,7,8};
        System.out.println(sol.maxSubArray(nums3));
    }
    public int maxSubArray(int[] nums) {
        int pre = 0;
        int max = nums[0];
        for (int x : nums) {
            pre = Math.max(pre + x, x);
            max = Math.max(max, pre);
        }
        return max;
    }
}
