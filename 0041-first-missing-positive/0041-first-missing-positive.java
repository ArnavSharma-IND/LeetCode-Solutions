class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        
        for(int i=0; i<n; i++) {
            int ele=nums[i];
            while(nums[i]>0 && nums[i]<=nums.length && nums[ele-1]!=nums[i]) {
            int temp=nums[ele-1];
            nums[ele-1]=nums[i];
            nums[i]=temp;
            ele=nums[i];
            }
        }

        for(int i=0 ; i<n ; i++){
            if(nums[i]!= i+1){
                return i+1;
            }
        }
        return n+1;
    }
}