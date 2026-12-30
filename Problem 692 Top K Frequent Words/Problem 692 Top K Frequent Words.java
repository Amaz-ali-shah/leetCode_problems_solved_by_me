class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        // Count frequency of each word
        Map<String, Integer> count = new HashMap<>();
        for (String word : words) {
            count.put(word, count.getOrDefault(word, 0) + 1);
        }
        
        // Use a min-heap (PriorityQueue) to keep top k frequent words
        // For same frequency, we want lexicographically smaller words first,
        // so in min-heap we reverse the comparison for lexicographical order
        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
            int freqA = count.get(a);
            int freqB = count.get(b);
            if (freqA != freqB) {
                return freqA - freqB; // smaller frequency comes first (gets removed)
            }
            return b.compareTo(a); // larger lexicographical word comes first (gets removed)
        });
        
        for (String word : count.keySet()) {
            heap.offer(word);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        
        // Build result in reverse order
        List<String> result = new ArrayList<>();
        while (!heap.isEmpty()) {
            result.add(heap.poll());
        }
        Collections.reverse(result);
        return result;
    }
}
