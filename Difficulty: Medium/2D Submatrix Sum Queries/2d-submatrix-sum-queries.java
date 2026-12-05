class Solution {
  public ArrayList<Integer> prefixSum2D(int[][] mat, int[][] queries) {
    // code here
    
    ArrayList<Integer> res = new ArrayList<>();
    for (int i = 1; i < mat[0].length; i++) {
      mat[0][i] = mat[0][i] + mat[0][i - 1];
    }
    for (int i = 1; i < mat.length; i++) {
      for (int j = 0; j < mat[0].length; j++) {
        if (j == 0) {
          mat[i][j] = mat[i][j] + mat[i - 1][j];
        } else {
          mat[i][j] = mat[i][j] + mat[i - 1][j]
                        + mat[i][j - 1] - mat[i - 1][j - 1];
        }
      }
    }
    for (int i = 0; i < queries.length; i++) {
      int r1 = queries[i][0];
      int c1 = queries[i][1];
      int r2 = queries[i][2];
      int c2 = queries[i][3];
      int sum = mat[r2][c2];
      if(r1>0) sum-=mat[r1-1][c2];
      if(c1>0) sum-= mat[r2][c1-1];
      if(r1>0 && c1>0) sum+=mat[r1-1][c1-1];
      res.add(sum);
    }
    return res;
  }
}
