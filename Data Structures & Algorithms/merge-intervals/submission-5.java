class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> res = new ArrayList<>();
        res.add(intervals[0]);
        for(int i=0; i<intervals.length; i++){
            int[] el = res.get(res.size() - 1);
            if(el[1] >= intervals[i][0]){
                el[0] = Math.min(el[0], intervals[i][0]);
                el[1] = Math.max(el[1], intervals[i][1]);
                res.remove(res.size()-1);
                res.add(el);
            }
            else{
                res.add(intervals[i]);
            }

        }
        return res.toArray(new int[res.size()][]);
        
    }
}
