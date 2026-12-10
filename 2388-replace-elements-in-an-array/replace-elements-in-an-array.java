class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for (int[] val : operations) {
            int curr = val[0];
            int rep = val[1];

            int idx = map.get(curr);
            map.remove(curr, idx);
            map.put(rep, idx);

            nums[idx] = rep;
        }

        return nums;
    }
}