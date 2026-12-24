class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int size = m + n;
        int[] mergedarray = new int[size];
        int index = 0;
        int i = 0;
        int j = 0;
        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                mergedarray[index] = nums1[i];
                i++;
            } else {
                mergedarray[index] = nums2[j];
                j++;
            }
            index++;
        }

        while (i < m) {
            mergedarray[index] = nums1[i];
            i++;
            index++;
        }

        while (j < n) {
            mergedarray[index] = nums2[j];
            j++;
            index++;
        }

        for (int k = 0; k < m + n; k++) {
            nums1[k] = mergedarray[k];
        }
    }
}