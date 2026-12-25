class Solution {
    public int[] sortedSquares(int[] nums) {
        // two pointer
        int l = 0;
        int r = nums.length - 1;
        int[] result = new int[nums.length];
        int index = nums.length - 1;
        while (l <= r) {
            int leftSq = nums[l] * nums[l];
            int rightSq = nums[r] * nums[r];

            if (leftSq > rightSq) {
                result[index] = leftSq;
                index--;
                l++;
            } else {
                result[index] = rightSq;
                index--;
                r--;
            }
        }
        return result;

        // Brute force
        // for (int i = 0; i < nums.length; i++) {
        //     nums[i] = nums[i] * nums[i];
        // }
        // for (int j = 0; j < nums.length; j++) {
        //     for (int k = j + 1; k < nums.length; k++) {
        //         if (nums[j] > nums[k]) {
        //             int temp = nums[j];
        //             nums[j] = nums[k];
        //             nums[k] = temp;
        //         }
        //     }
        // }
        // return nums;
    }
}