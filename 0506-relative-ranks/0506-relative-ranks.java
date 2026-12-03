import java.util.*;

class Solution {

    static class Athlete implements Comparable<Athlete> {
        int score;
        int idx;

        Athlete(int score, int idx) {
            this.score = score;
            this.idx = idx;
        }

        @Override
        public int compareTo(Athlete a2) {
            return a2.score - this.score;
        }
    }

    public String[] findRelativeRanks(int[] score) {

        PriorityQueue<Athlete> pq = new PriorityQueue<>();

        for(int i = 0; i < score.length; i++) {
            pq.add(new Athlete(score[i], i));
        }

        String ans[] = new String[score.length];

        int rank = 1;

        while(!pq.isEmpty()) {

            Athlete a = pq.remove();

            if(rank == 1) {
                ans[a.idx] = "Gold Medal";
            }
            else if(rank == 2) {
                ans[a.idx] = "Silver Medal";
            }
            else if(rank == 3) {
                ans[a.idx] = "Bronze Medal";
            }
            else {
                ans[a.idx] = String.valueOf(rank);
            }

            rank++;
        }

        return ans;
    }
}