class Solution {
    public void recursion(int[] arr,int trg,int idx,List<List<Integer>> ans,List<Integer> temp){
        
        if(trg==0){
            ans.add(new ArrayList(temp));
            return;
        }
        for(int i=idx; i<arr.length; i++){
            if(i>idx && arr[i]==arr[i-1]) continue;
            if(arr[i]>trg) break;
            temp.add(arr[i]);
            recursion(arr,trg-arr[i],i+1,ans,temp);
            temp.remove(temp.size()-1);
            
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        recursion(candidates,target,0,ans,temp);
        return ans;
    }
}