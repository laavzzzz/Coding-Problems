import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // allowed[c] = set of characters that c can be replaced by (including c itself)
        Map<Character, Set<Character>> allowed = new HashMap<>();

        for (char[] mapping : mappings) {
            char from = mapping[0], to = mapping[1];
            allowed.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        }

        int sLen = s.length(), subLen = sub.length();

        for (int start = 0; start + subLen <= sLen; start++) {
            if (matchesAt(s, sub, start, allowed)) {
                return true;
            }
        }

        return false;
    }

    private boolean matchesAt(String s, String sub, int start, Map<Character, Set<Character>> allowed) {
        for (int j = 0; j < sub.length(); j++) {
            char subChar = sub.charAt(j);
            char sChar = s.charAt(start + j);

            if (subChar == sChar) {
                continue; // no replacement needed
            }

            Set<Character> replacements = allowed.get(subChar);
            if (replacements == null || !replacements.contains(sChar)) {
                return false; // no valid mapping turns subChar into sChar
            }
        }
        return true;
    }
}