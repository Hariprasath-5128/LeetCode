class Solution {
    public int[] findPeakGrid(int[][] mat) {
        /*
        //We'll iterate through the rows here
        int n = mat.length;
        int m = mat[0].length;

        for(int i = 0; i < n; i++){
            int low = 0;
            int high = m-1;

            while(low < high){
                int mid = low + (high - low)/2;

                if(mat[i][mid] < mat[i][mid+1])
                    low = mid + 1;
                else
                    high = mid;

            }
            if(i == 0){
                if(mat[i][low] > mat[i+1][low])
                    return new int[] {i, low};
            }
            else if(i == n-1){
                if(mat[i][low] > mat[i-1][low])
                    return new int[] {i, low};
            }
            else{
                if(mat[i][low] > mat[i+1][low] && mat[i][low] > mat[i-1][low])
                    return new int[] {i, low};
            }
        }

        return new int[] {-1, -1};
        */

        //Another version; like finding the peak element of the array (containing the max element of each column)
        //Above code is incorrect - as it finds only the local maxima and then checking the surronding/adjacent element; this code finds the global maxima

        int n = mat.length;
        int m = mat[0].length;

        int low = 0;
        int high = m - 1;

        while(low <= high){

            int mid = low + (high - low)/2;

            int[] temp = maxCol(mid, mat);

            int row = temp[1];
            int maxVal = temp[0];

            int left = (mid > 0) ? mat[row][mid-1] : -1;
            int right = (mid < m-1) ? mat[row][mid+1] : -1;

            if(maxVal > left && maxVal > right)
                return new int[]{row, mid};

            else if(maxVal < right)
                low = mid + 1;

            else
                high = mid - 1;
        }

        return new int[]{-1, -1};
    }

    public int[] maxCol(int mid, int[][] mat){

        int ptr = -1;
        int maxVal = Integer.MIN_VALUE;

        for(int i = 0; i < mat.length; i++){

            if(maxVal < mat[i][mid]){
                ptr = i;
                maxVal = mat[i][mid];
            }
        }

        return new int[]{maxVal, ptr};
    }
}