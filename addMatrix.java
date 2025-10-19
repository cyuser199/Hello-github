public class addMatrix {
public static float[][] adddMatrix(float[][] matrixOne,float[][] matrixTwo){
    float[][] returnMatrix=new float[matrixOne.length][matrixOne[0].length];
    for(int i=0;i<matrixOne.length;i++){
        for(int j=0;j<matrixOne[0].length;j++){
            returnMatrix[i][j]=matrixOne[i][j]+matrixTwo[i][j];
        }
    }
    return returnMatrix;
}
}