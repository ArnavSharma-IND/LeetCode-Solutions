class Solution {
    public int longestConsecutive(int[] nums) 
    {
        if(nums.length==0 || nums==null) return 0;
        int[] nodup = Arrays.stream(nums).sorted().distinct().toArray();
        int count=1;
        int largest=1;
        for(int i=0;i<nodup.length-1;i++)
        {
            if(nodup[i]+1==nodup[i+1])
            {
                count++;
            }
            else
            {
                largest=Math.max(largest,count);
                count=1;
            }
            
        }
        return Math.max(largest,count);
    }
}