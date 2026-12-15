class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0;i<image.length;i++)
        {
            int left=0,right=image[i].length-1;
            while(left<right)
            {
                int temp=image[i][right];
                image[i][right]=image[i][left];
                image[i][left]=temp;
                left++;
                right--;
            }
        }
            for(int i=0;i<image.length;i++)
            {
                for(int j=0;j<image.length;j++)
            { 
                image[i][j]=1-image[i][j];
            }
            }

        return image;
    }
}