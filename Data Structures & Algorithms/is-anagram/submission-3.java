class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> mapaS = contador(s);
        HashMap<Character, Integer> mapaT = contador(t);

        return compareMap(mapaS, mapaT);
        
    }

    public HashMap<Character, Integer> contador(String s) {
        HashMap<Character, Integer> mapa = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            mapa.put(c, mapa.containsKey(c) ? mapa.get(c) + 1 : 1);
        }

        return mapa;
    }

    public boolean compareMap (HashMap<Character, Integer> m1, HashMap<Character, Integer> m2) {
        if(m1.size() == m2.size()) {
            Set<Character> s1 = m1.keySet();
            for(Character c: s1){
                if(m2.containsKey(c)) {
                    if(!m2.get(c).equals(m1.get(c))) {
                        return false;
                    }
                } else {
                    return false;
                }
            }

            return true;
        } 
        
        return false;

    }
}
