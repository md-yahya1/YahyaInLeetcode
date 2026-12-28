class Solution {
    public List<Integer> findSubstring(String s, String[] words) {

        List<Integer> ans = new ArrayList<>();
        
        int n = s.length();
        int m = words.length;
        int k = words[0].length();
        int total = k * m;

        if(n < total) return ans;

        HashMap<String, Integer> map = new HashMap<>();

        for(int i=0; i<words.length; i++)
        {
            map.put(words[i], map.getOrDefault(words[i], 0) + 1);
        }

        
        for(int offset = 0; offset < k; offset++)
        {
            HashMap<String, Integer> window = new HashMap<>();

            int left = offset;
            int count = 0;

            for(int right = offset; right + k <= n; right += k)
            {
                String str = s.substring(right, right + k);

                // Invalid word
                if(!map.containsKey(str))
                {
                    window.clear();
                    count = 0;
                    left = right + k;
                    continue;
                }

                window.put( str, window.getOrDefault(str, 0)  + 1);
                count++;

                // Remove Excess occurances

                while(window.get(str) > map.get(str))
                {
                    // Left side removal
                    String removed = s.substring(left, left + k);

                    window.put(removed, window.get(removed) - 1);

                    if(window.get(removed) == 0)
                    {
                        window.remove(removed);
                    }

                    left += k;
                    count--;
                }

                // All Matched

                if(count == m)
                {
                    ans.add(left);

                    // Shrink to find overlapping matches
                    String removed = s.substring(left, left + k);

                    window.put(removed , window.get(removed) - 1);

                    if(window.get(removed) == 0)
                    {
                        window.remove(removed);
                    }


                    left += k;
                    count--;
                }

            }
        }

        return ans;
    }
}