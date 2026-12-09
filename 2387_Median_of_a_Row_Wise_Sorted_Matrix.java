import java.util.*;

class Solution {
    //Upper Bound (UB) tells you the number of elements that are less than or equal to the given value.
    public int sumUpperBound(int value, int[][] matrix){
        int count = 0;
        int n = matrix.length;
        int m = matrix[0].length;

        for(int i = 0; i < n; i++){
          int low = 0;
          int high = m;

          while(low < high){
            int mid = low + (high - low)/2;

            if(matrix[i][mid] > value)
                high = mid;

            else if(matrix[i][mid] <= value)
                low = mid + 1;
          }
          count += low;
          //System.out.println("On row "+ i + "; UB Count : "+ low);
      }
        
      //System.out.println("value: " + value + "  UB: " + count + "\n\n");
      return count;
    }

    public int findMedian(int[][] matrix) {
      int low = Integer.MAX_VALUE;
      int high = Integer.MIN_VALUE;
      int n = matrix.length;
      int m = matrix[0].length;
      int tar_ind = ((n*m)/2) + 1;
      //System.out.println("Target Index: " + tar_ind);

      for(int i = 0; i < n; i++){
          for(int j = 0; j < m; j++){
              if(low > matrix[i][j])
                low = matrix[i][j];

              else if(high < matrix[i][j])
                high = matrix[i][j];
          }
      }

      while(low < high){
        int mid = low + (high - low)/2;
        int count = sumUpperBound(mid, matrix);

        if(count < tar_ind)
            low = mid+1;
        
        else
            high = mid;
      }
        
      return low;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] matrix = new int[n][m];
    
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
    
        Solution obj = new Solution();
        System.out.println(obj.findMedian(matrix));
        sc.close();
    }
}
