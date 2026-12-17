class Solution {
    public void sortColors(int[] nums) {

        int low=0;
        int mid=0;              // Intialize Three Pointers
        int high=nums.length-1;

        while(mid<=high){
            if(nums[mid]==0){           
                int temp=nums[low];         // Move Zero to the beginning 
                nums[low]=nums[mid];            
                nums[mid]=temp;

                low++;
                mid++;                  // Move both pointers
            }
            else if(nums[mid]==1){              // If the current num is 1 then it is at correct pos
                    mid++;              
                }
                else{
                    int temp=nums[mid];
                    nums[mid]=nums[high];           // If the current num is 2 move it to the end 
                    nums[high]=temp;

                    high--;
                }
            }
        }
        
    }
