class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m -1;
        int j = n -1;
        int wr = nums1.length -1;
        while (j >= 0 && i >= 0) {
            if (nums2[j] >= nums1[i]) {
                nums1[wr] = nums2[j];
                j--;
                wr--;
            } else {
                nums1[wr] = nums1[i];
                i--;
                wr--;
            }
        }

        while (j >= 0) {
            nums1[wr] = nums2[j];
            j--;
            wr--;
        }
    }
}