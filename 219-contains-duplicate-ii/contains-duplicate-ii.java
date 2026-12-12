class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        
        HashSet<Integer> map = new HashSet<>();
        for(int no=0; no<nums.length; no++)
        {
            if(map.contains(nums[no]))
            {
                return true;
            }

            map.add(nums[no]);


            if(map.size() > k)
            {
                map.remove(nums[no-k]);
            }
        }

        return false;
    }
}