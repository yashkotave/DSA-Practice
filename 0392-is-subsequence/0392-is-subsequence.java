class Solution {
    public boolean isSubsequence(String s, String t) {
        // Base edge case: an empty string is always a valid subsequence
        if (s == null || s.length() == 0) {
            return true;
        }

        // If target string is null or shorter than s, it cannot contain s
        if (t == null || s.length() > t.length()) {
            return false;
        }

        int p1 = 0; // Pointer for string s
        int p2 = 0; // Pointer for string t

        int sLen = s.length();
        int tLen = t.length();

        while (p1 < sLen && p2 < tLen) {
            // If characters match, advance candidate pointer
            if (s.charAt(p1) == t.charAt(p2)) {
                p1++;
            }
            // Always advance target container pointer
            p2++;
        }

        // If p1 traversed all characters of s, s is a subsequence of t
        return p1 == sLen;
    }
}