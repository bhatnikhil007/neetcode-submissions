class Solution {
    public int diagonalSum(int[][] mat) {
        int result=0;
        for(int i=0;i<mat.length; i++){
            result=result+mat[i][i]+mat[i][mat.length-1-i];
        }
        int index=0;
        if(mat.length%2!=0){
            return result- mat[(mat.length-1)/2][(mat.length-1)/2];
        }
        
        return result;
    }
}