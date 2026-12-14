class Solution {
    public String Sort(String word)
    {
        char[] charWord = word.toCharArray();
        Arrays.sort(charWord);
        String newWord = new String(charWord);

        return newWord;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        
        List<List<String>> ans = new ArrayList<>();
        HashMap<String, List<String>> set = new HashMap<>();
    
        for(int i=0; i<strs.length; i++)
        {
            String word = strs[i];
            String sortedWord = Sort(word);
            if(set.containsKey(sortedWord))
            {
                set.get(sortedWord).add(word);
            }
            else{

                List<String> curr = new ArrayList<>();
                curr.add(word);
                set.put(sortedWord, curr);
            }
        }

        ans.addAll(set.values());

        return ans;
    }
}