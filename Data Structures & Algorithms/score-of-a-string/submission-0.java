class Solution {
    public int scoreOfString(String s) {
        
        int value = 0;
        int[] ascii = characterToAscii(s);

        for(int i = 0; i < s.length() - 1; i++) {
            value += Math.abs(ascii[i+1] - ascii[i]);
        }

        return value;
    }

    public int[] characterToAscii(String s) {
        
        int[] ascii = new int[s.length()];

        for(int i = 0; i < s.length(); i++) {
            ascii[i] = s.charAt(i);
        }

        return ascii;
    }
}