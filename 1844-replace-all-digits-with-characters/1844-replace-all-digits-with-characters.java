class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            char base = chars[i - 1];
            int shiftAmount = chars[i] - '0';
            chars[i] = (char) (base + shiftAmount);
        }

        return new String(chars);
    }
}