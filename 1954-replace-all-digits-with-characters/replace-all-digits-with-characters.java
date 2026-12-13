class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i < n; i += 2) {
            char prev = s.charAt(i - 1);
            char curr = s.charAt(i);
            sb.append(prev).append((char) ((curr - '0') + prev));
        }

        return n == sb.length() ? sb.toString() : sb.toString() + s.charAt(n - 1);
    }
}