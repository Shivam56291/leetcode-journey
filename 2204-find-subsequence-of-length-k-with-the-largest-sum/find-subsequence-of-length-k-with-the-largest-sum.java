class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        
        int n = nums.length;
        Integer[] indices = new Integer[n];
        for(int i=0; i<n; i++){
            indices[i] = i;
        }

        Arrays.sort(indices, (a,b)-> nums[b] - nums[a]);

        int[] selected = new int[k];

        for(int i=0; i<k; i++){
            selected[i] = indices[i];
        }

        Arrays.sort(selected);

        int[] ans = new int[k];

        for(int i=0; i<k; i++){
            ans[i] = nums[selected[i]];
        }

        return ans;
    }
}