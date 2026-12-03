class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> anagrams = new ArrayList<>();
        Map<String, List<String>> res = new HashMap<>();

        for(int i = 0; i<strs.length; i++){
            int[] ana = getAnagram(strs[i]);
            String key = Arrays.toString(ana);

            res.putIfAbsent(key, new ArrayList<>());
            res.get(key).add(strs[i]);
        }

        return new ArrayList<>(res.values());
    }

    // public Map<Character, Integer> getAnagrams(String s){
    //     Map<Character, Integer> map = new HashMap<>();
    //     for(int i = 0; i<s.length(); i++){
    //         map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
    //     }

    //     return map;
    // }

    public int[] getAnagram(String s){
        int[] count = new int[26];
        for(char c : s.toCharArray()){
            count[c - 'a']++;
        }

        return count;
    }
}
