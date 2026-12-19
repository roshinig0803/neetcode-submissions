class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Store unique elements
        List<Integer> list = new ArrayList<>(map.keySet());

        // Sort by frequency
        list.sort((a, b) -> map.get(b) - map.get(a));

        // Get top K elements
        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}