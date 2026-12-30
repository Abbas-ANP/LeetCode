class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> f = new LinkedHashMap<>();

        for (String s : arr) {
            f.put(s, f.getOrDefault(s, 0) + 1);
        }

        int count = 0;

        for (Map.Entry<String, Integer> e : f.entrySet()) {
            if (e.getValue() == 1) {
                count++;

                if (count == k) return e.getKey();
            }
        }

        return "";
    }
}