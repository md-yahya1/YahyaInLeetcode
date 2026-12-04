class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        HashSet<Character> map = new HashSet<>();

        int answer = 0;
        int left = 0;
        int right = 0;
        int n = s.length();

        while(right < n)
        {
            if(!map.contains(s.charAt(right)))
            {
                map.add(s.charAt(right));
                answer = Math.max(answer, right - left +1);
                right++;
            }
            else{
                map.remove(s.charAt(left));
                left++;
            }
        }

        return answer;
    }
}