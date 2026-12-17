class Solution {
    public int majorityElement(int[] nums) {

        int candidate =0;       //Store the Majority Element

        int count=0;            // Track the count of element

        for(int i=0;i<nums.length;i++){     //Traverse the Array

            if(count==0){
                candidate=nums[i];          // If count becomes zero, select the new num
            }
            if(nums[i]==candidate){
                    count++;                //if current element matches, Increase the count
            }else{
                count--;                    // If element is different decrease the count
            }
        }
        return candidate;
        
    }
}