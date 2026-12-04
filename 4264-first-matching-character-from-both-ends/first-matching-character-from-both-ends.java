class Solution {
    public int firstMatchingIndex(String s) {
        
        int left = 0;
        int right = s.length()-1;

        while(left < s.length() && (s.charAt(left) != s.charAt(right)))
        {
            left++;
            right--;
        }

        return left == s.length()? -1 : left ;
    }
}