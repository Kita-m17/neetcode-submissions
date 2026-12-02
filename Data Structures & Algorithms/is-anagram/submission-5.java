class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }
        Map<Character, Integer> mapS = getAnagram(s);
        Map<Character, Integer> mapT = getAnagram(t);
        return mapS.equals(mapT);
        
    }
    
    public Map<Character, Integer> getAnagram(String s){
        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0; i<s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        return map;
    }
    
}
