class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> grupos = new HashMap<>();

        for (String s : strs) {
            char[] caracteres = s.toCharArray();
            Arrays.sort(caracteres);
            String clave = new String(caracteres);

            if (!grupos.containsKey(clave)) {
                grupos.put(clave, new ArrayList<>());
            }

            grupos.get(clave).add(s);
        }

        return new ArrayList<>(grupos.values());
    }
}
