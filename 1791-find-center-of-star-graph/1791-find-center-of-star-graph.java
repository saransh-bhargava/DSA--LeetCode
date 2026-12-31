class Solution {
    public int findCenter(int[][] edges) {
        int common = 0;

        if(edges[0][0] == edges[1][0]){
            common = edges[0][0];
        }else if(edges[0][0] == edges[1][1]){
            common = edges[0][0];
        }else if(edges[0][1] == edges[1][0]){
            common = edges[0][1];
        }else{
            common = edges[0][1];
        }
        return common;
    }
}