class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();

        for (int i: nums) {
            m.put(i, m.getOrDefault(i, 0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(m.get(a), m.get(b)));

        for (int num: m.keySet()) {
            pq.offer(num);
            if (pq.size() > k) {
                pq.poll();
            }

        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }

        return result;
    }
}
