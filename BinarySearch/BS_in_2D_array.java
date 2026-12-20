class BinarySearch2DArray{
    public static void main(String[] args)
    {
        int[][] matrix = {{10,20,30,40},{15,25,35,45},{28,29,37,49},{33,34,38,50}};
        int target = 29;
        int[] res = {-1,-1};
        int row = 0, col = matrix.length-1;
        while(row<matrix.length && col>=0)
        {
            if(matrix[row][col]==target)
            {
                res[0] = row;
                res[1] = col;
                break;
            }
            else if(matrix[row][col]<target)
            {
                row+=1;
            }
            else
            {
                col-=1;
            }
        }
        for(int i=0;i<res.length;i++)
        {
            System.out.print(res[i]+" ");
        }
    }
}