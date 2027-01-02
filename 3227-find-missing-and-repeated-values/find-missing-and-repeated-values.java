class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int sum = 0;
         int max = 0;
         for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                int num = grid[i][j];
                if(num > max) max = num;
            }
         }

        boolean[] freq = new boolean[max+1];
        int dup = -1;
       
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                int num = grid[i][j];
                sum += num;
                if(freq[num]==false) freq[num]=true;
                else dup = num;
            }
        }
        for(int i=1;i<freq.length;i++){
            if(freq[i]==false) return new int[]{dup,i};
        }
       
        return new int[]{dup,max+1};

    }
}