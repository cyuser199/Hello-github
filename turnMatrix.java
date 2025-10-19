public class turnMatrix {
    public static float[][] returnMatrix(float[][] matrix){
        float[][] returnMatrix=new float[matrix[0].length][matrix.length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                returnMatrix[j][i]=matrix[i][j];
            }
        }
        return returnMatrix;
    }
}
