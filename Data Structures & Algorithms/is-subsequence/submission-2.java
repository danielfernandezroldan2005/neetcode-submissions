class Solution {
    public boolean isSubsequence(String s, String t) {
        int pos = 0;
        for(int i = 0; i < s.length(); i++) {
            pos = findLetter(pos, s.charAt(i), t);

            if(pos == -1) return false;
        }
        return true;
    }

    public int findLetter(int pos, Character c, String t) {
        for(int i = pos; i < t.length(); i++) {
            if(t.charAt(i) == c) {
                return i + 1;
            }
        }

        return -1;
    }
}