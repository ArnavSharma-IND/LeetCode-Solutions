class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int n = intervals.length;
        int [][] ans = new int [n + 1][2];

        for(int i = 0; i < n; i++){

            ans[i] = intervals[i];

        }

        ans[n] = newInterval;

        Arrays.sort(ans , (a , b) ->
        a[0] - b[0]
        );
        
        List<int[]> list = new ArrayList<>();

        for(int i = 0; i < ans.length; i++){

            if(list.isEmpty() || list.get(list.size() - 1)[1] < ans[i][0]){

                list.add(ans[i]);

            }else{
 
                list.get(list.size() - 1)[1] =
                Math.max(list.get(list.size() - 1)[1] , ans[i][1]);

            }
        }
        return list.toArray(new int[list.size()][]);
    }
}