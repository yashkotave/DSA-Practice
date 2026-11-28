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

        int i =0;
        int j =0;
        while(i<s.length() && j<t.length()){
            if(s.charAt(i)== t.charAt(j)){
                i++;
            }
            j++;
        }
    return i == s.length();
    }
}