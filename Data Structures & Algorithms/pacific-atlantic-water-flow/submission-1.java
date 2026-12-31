class Solution {
    private Set<List<Integer>> pc;
    private Set<List<Integer>> atl;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int col = heights[0].length;
        int row = heights.length;
        pc = new HashSet<>();
        atl = new HashSet<>();
        for(int i = 0; i<col; i++){
            dfs(0,i,heights[0][i], pc, heights);
            dfs(row-1, i, heights[row-1][i], atl, heights);
        }
        for(int i = 0; i<row; i++){
            dfs(i,0, heights[i][0], pc, heights);
            dfs(i, col-1, heights[i][col-1], atl, heights);
        }
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0; i<row;i++){
            for(int j=0; j<col; j++){
                if(pc.contains(Arrays.asList(i,j)) &&
                atl.contains(Arrays.asList(i,j))){
                    res.add(Arrays.asList(i,j));
                }
            }
        }
        return res;
    }

    private void dfs(int r, int c, int prevH, Set<List<Integer>> visited , int[][] heights){
       if(visited.contains(Arrays.asList(r,c))){
         return;
       }
       if(r<0 || c<0 || r>= heights.length || c== heights[0].length || heights[r][c]<prevH)
         return;
       visited.add(Arrays.asList(r,c));
       dfs(r-1,c,heights[r][c],visited,heights);
       dfs(r+1,c,heights[r][c],visited,heights);
       dfs(r,c-1,heights[r][c],visited,heights);
       dfs(r,c+1,heights[r][c],visited,heights);
    }
}
