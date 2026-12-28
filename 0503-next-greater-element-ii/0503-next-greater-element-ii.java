class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        for (int i=0;i<n;i++){
            ans[i]=-1;
        }
        int[] st=new int[n];
        int top=-1;
        for (int i=0;i<2*n;i++){
            int idx=i%n;
            int curr=nums[idx];
            while (top>=0 && nums[st[top]]<curr){
                ans[st[top--]]=curr;
            }
            if (i<n){
                st[++top]=idx;
            }
        }
        return ans;
    }
}