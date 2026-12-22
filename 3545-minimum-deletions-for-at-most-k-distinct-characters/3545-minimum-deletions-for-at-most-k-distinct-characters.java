class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.merge(c, 1, Integer::sum);
        }

        int distinct = freq.size();
        if (distinct <= k) {
            return 0;
        }

        List<Integer> counts = new ArrayList<>(freq.values());
        Collections.sort(counts);

        int deletions = 0;
        int toRemove = distinct - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }
        return deletions;
    }
}