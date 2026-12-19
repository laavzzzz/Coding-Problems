class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder built = new StringBuilder();

        for (String word : words) {
            built.append(word);

            if (built.length() == s.length()) {
                return built.toString().equals(s);
            }
            if (built.length() > s.length()) {
                return false; // overshot, can never match exactly
            }
        }

        return false; // ran out of words without reaching s's length
    }
}