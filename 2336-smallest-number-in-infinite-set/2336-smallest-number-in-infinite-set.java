import java.util.*;

class SmallestInfiniteSet {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    HashSet<Integer> set = new HashSet<>();

    int curr = 1;

    public SmallestInfiniteSet() {
    }

    public int popSmallest() {

        if(!pq.isEmpty()) {
            int num = pq.remove();
            set.remove(num);
            return num;
        }

        return curr++;
    }

    public void addBack(int num) {

        if(num < curr && !set.contains(num)) {
            pq.add(num);
            set.add(num)
        }
    }
}