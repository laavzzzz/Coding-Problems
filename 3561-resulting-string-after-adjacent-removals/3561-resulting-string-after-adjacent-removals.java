class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (stack.length() > 0 && isConsecutive(stack.charAt(stack.length() - 1), c)) {
                stack.deleteCharAt(stack.length() - 1); // remove the pair
            } else {
                stack.append(c);
            }
        }

        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25; // 25 handles the circular 'a'/'z' wrap
    }
}