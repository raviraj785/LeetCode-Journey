import java.util.PriorityQueue;

class Solution {

    static class Pair implements Comparable<Pair> {
        int val;
        int idx;

        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }

   
        public int compareTo(Pair p2) {
            return Integer.compare(p2.val, this.val);
        }
    }
    public int maxResult(int[] nums, int k) {

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        int score = nums[0];

        pq.add(new Pair(score, 0));

        for (int i = 1; i < nums.length; i++) {

            while (!pq.isEmpty() &&
                   pq.peek().idx < i - k) {

                pq.remove();
            }

            score = nums[i] + pq.peek().val;

            pq.add(new Pair(score, i));
        }

        return score;
    }
}