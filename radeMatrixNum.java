public class radeMatrixNum {
    public static float[][] radeMatrixNumber(float[][] matrix, float num){
        float[][] returnMatrix=new float[matrix.length][matrix[0].length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                returnMatrix[i][j]=matrix[i][j]*num;
            }
        }
        return returnMatrix;
    }
}