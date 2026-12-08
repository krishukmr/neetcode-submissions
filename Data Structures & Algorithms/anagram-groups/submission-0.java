class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> anagramBuckets = new HashMap <>();
        // taking each word
        for(String word : strs){
            char [] letters = word.toCharArray();
            Arrays.sort(letters);
            String sortedId = new String(letters);
            // if id doesnt contain
            if(!anagramBuckets.containsKey(sortedId)){
                anagramBuckets.put(sortedId,new ArrayList<>());
            }
            anagramBuckets.get(sortedId).add(word); 
        }
        return new ArrayList <>(anagramBuckets.values());
    }
}
