/*
 * Problem: 0498 - Diagonal Traverse
 * Difficulty: Medium
 * URL: https://leetcode.com/problems/diagonal-traverse/
 * 
 * Description:
 * Given an m x n matrix mat, return an array of all the elements of the array in a diagonal order.
 * 
 *  
 * Example 1:
 * 
 * Input: mat = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: [1,2,4,7,5,3,6,8,9]
 * 
 * 
 * Example 2:
 * 
 * Input: mat = [[1,2],[3,4]]
 * Output: [1,2,3,4]
 * 
 * 
 *  
 * Constraints:
 * 
 * 
 * 	m == mat.length
 * 	n == mat[i].length
 * 	1 <= m, n <= 104
 * 	1 <= m * n <= 104
 * 	-105 <= mat[i][j] <= 105
 * 
 * Sample Test Case:
 *   [[1,2,3],[4,5,6],[7,8,9]]
 */

class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int row = mat.length;
        int col = mat[0].length;
        int ans[] = new int[row*col];
        int k = 0;
        for(int d=0;d<row+col-1;d++){
            if(d%2==0){
                int i = Math.min(d,row-1);
                int j = d-i;
                while(i>=0 && j<col){
                    ans[k++] = mat[i][j];
                    i--;
                    j++;
                }
            }
            else{
                int i = Math.min(d,col-1);
                int j = d-i;
                while(i>=0 && j<row){
                    ans[k++] = mat[j][i];
                    i--;
                    j++;
                }
            }
        }
        return ans;
    }
}