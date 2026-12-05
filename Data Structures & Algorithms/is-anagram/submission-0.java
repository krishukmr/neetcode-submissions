class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()!=t.length()){
            return false;
        }

        // creating hash map
        HashMap <Character,Integer> letterCount= new HashMap<>();

        // making tally sheet s
        for(char c: s.toCharArray()){
            int currentCount = letterCount.getOrDefault(c,0);
            letterCount.put(c,currentCount+1);
        }

        // subtracting tally sheet {t}
        for(char c : t.toCharArray()){
            if(!letterCount.containsKey(c)||letterCount.get(c)==0){
                return false;
            }
            int currentCount = letterCount.get(c);
            letterCount.put(c,currentCount-1);
        }
        return true;

    }
}
