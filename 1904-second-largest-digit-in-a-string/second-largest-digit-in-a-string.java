class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int[] nums = new int[n];
        int k = 0;

        for(int i = 0; i < n; i++) {
            char a = s.charAt(i);

            if(Character.isDigit(a)) {
                nums[k++] = a - '0';
            }
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for(int i = 0; i < k; i++) {
            if(nums[i] > max1) {
                max2 = max1;
                max1 = nums[i];
            }
            else if(nums[i] < max1 && nums[i] > max2) {
                max2 = nums[i];
            }
        }

        return max2 == Integer.MIN_VALUE ? -1 : max2;
    }
}