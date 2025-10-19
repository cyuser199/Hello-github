public class radeMatrix {
    public static float[][] radeMatrix12(float[][] matrix1,float[][] matrix2){
        int hang=matrix1.length,lie=matrix2[0].length;
        float[][] returnMatrix=new float[matrix1.length][matrix2[0].length];
        for(int i=0;i<hang;i++){
            float count=0;
            for(int j=0;j<lie;j++){
              for(int k=0;k<matrix1[0].length;k++){
                count+=matrix1[i][k]*matrix2[k][j];
              }   
             returnMatrix[i][j]=count;
             count=0;
            }
        }
        return returnMatrix;
    }
}
