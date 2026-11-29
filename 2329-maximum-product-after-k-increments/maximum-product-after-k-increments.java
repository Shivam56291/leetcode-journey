class Solution {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i : nums){
            pq.offer(i);
        }

        for(int i=0; i<k; i++){
            pq.offer(pq.remove() + 1);
        }

        long res = 1;
        int mod = 1_000_000_007;

        while (!pq.isEmpty()) {
            res = (res * pq.remove()) % mod;
        }

        return (int) res;
    }
}