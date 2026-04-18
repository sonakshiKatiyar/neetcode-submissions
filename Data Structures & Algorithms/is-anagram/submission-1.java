class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;
        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            int sCount = sMap.getOrDefault(s.charAt(i), 0); sMap.put(s.charAt(i), sCount + 1);
            int tCount = tMap.getOrDefault(t.charAt(i), 0); tMap.put(t.charAt(i), tCount + 1);
        }
        System.out.println("sMap size: "+sMap.size());
        System.out.println("tMap size: "+tMap.size());

        for (Map.Entry<Character, Integer> entry : sMap.entrySet()) {
            System.out.println(entry.getKey() + " --> sMap: " + entry.getValue()+" tMap: "+tMap.get(entry.getKey()));
            if (!entry.getValue().equals(tMap.get(entry.getKey()))){
                System.out.println("--aaa--");
                return false;
            }
        }
        return true;
    }
}
