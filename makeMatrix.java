import java.util.*;
public class makeMatrix {
    public static float[][] MakeMatrix(int rows, int cols) {
        Scanner scan=new Scanner(System.in);
        float[][] matrix=new float[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                matrix[i][j]=scan.nextFloat();
            }
        }
        return matrix;
    }
}
