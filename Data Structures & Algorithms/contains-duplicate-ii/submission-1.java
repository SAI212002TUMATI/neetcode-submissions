class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

    HashMap<Integer,Integer> map= new HashMap<>();  //Store each num and its recent and its recent index

        for(int i=0;i<nums.length;i++){     //Traverse the Array
            if(map.containsKey(nums[i])){       //Check whether the current num already exists
                
                
                int previousIndex = map.get(nums[i]);     //cal the distance between current and previous
                if(i-previousIndex<=k){
                    return true;
                }
            }
            map.put(nums[i],i);     //Store or update the current number's index
        }
        return false;
        
    }
}