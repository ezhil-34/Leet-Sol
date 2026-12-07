class Solution {
    public int[][] resultGrid(int[][] image, int threshold) {
        int m = image.length;
        int n = image[0].length;

        int[][] sum = new int[m][n];
        int[][] cnt = new int[m][n];

        for(int i = 0;i<=m-3;i++){
            for(int j = 0;j<=n-3;j++){

                int total = 0;
                boolean valid = true;

                for(int r = i;r<i+3;r++){
                    for(int c = j;c<j+3;c++){

                        total+=image[r][c];

                        if(c<j+2 && Math.abs(image[r][c] - image[r][c+1]) > threshold){
                            valid = false;

                        }

                        if(r<i+2 && Math.abs(image[r][c] - image[r+1][c]) > threshold){
                            valid = false;
                        }
                    }
                }

                if(valid){
                    int avg = total / 9;

                    for(int r = i;r<i+3;r++){
                        for(int c = j;c<j+3;c++){
                            sum[r][c] +=avg;

                            cnt[r][c]++;
                        }
                    }
                }



            }
        }

        int[][] res = new int[m][n];

        for(int i = 0;i<m;i++){
            for(int j =0;j<n;j++){

                if(cnt[i][j] == 0){
                    res[i][j] = image[i][j];
                }

                else{
                    res[i][j] = sum[i][j] / cnt[i][j];
                }
            }
        }

        return res;
    }
}