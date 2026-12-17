class Solution {
    public int appendCharacters(String s, String t) {
        return t.length() - maxCoincidence(s, t);
    }

    public int maxCoincidence(String s, String t) {

        int posLast = 0;
        int cont = 0;

        for(int i = 0; i < t.length(); i++) {
            posLast = positionOfALetter(s, t.charAt(i), posLast);
            
            if(posLast == -1) {
                return cont;
            }

            cont++;
            posLast++;
        }

        return cont;
    }

    public int positionOfALetter(String s, char c, int posIni) {
        
        for(int i = posIni; i < s.length(); i++) {
            if(s.charAt(i) == c) {
                return i;
            }
        }

        return -1;
    }
}