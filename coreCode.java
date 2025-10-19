import java.util.*;
public class coreCode {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        System.out.println("请输入您需要进行的运算：");
        while(true){
            System.out.println("1.矩阵加法");
            System.out.println("2.矩阵数乘");
            System.out.println("3.矩阵相乘");
            System.out.println("4.矩阵转置");
            System.out.println("5.逆矩阵");
            System.out.println("6.退出");
            int choice=scan.nextInt();
            switch(choice){
                case 1:
                System.out.println("请输入您需要相加矩阵的行数和列数：");
                int rows=scan.nextInt();
                int cols=scan.nextInt();
                System.out.println("请输入第一个矩阵：");
                float[][] matrixOne=makeMatrix.MakeMatrix(rows,cols);
                System.out.println("请输入第二个矩阵：");
                float[][] matrixTwo=makeMatrix.MakeMatrix(rows,cols);
                float[][] result=addMatrix.adddMatrix(matrixOne,matrixTwo);
                System.out.println("相加后的矩阵为：");
                printMatrix.printfMatrix(result);
                break;

                case 2:
                System.out.println("请输入您需要数乘矩阵的行数和列数：");
                int r=scan.nextInt();
                int c=scan.nextInt();
                System.out.println("请输入要进行数乘操作的矩阵：");
                float[][] matrixN=makeMatrix.MakeMatrix(r,c);
                System.out.println("请输入需要数乘多少");
                float num=scan.nextFloat();
                float[][] returnMatrixN=radeMatrixNum.radeMatrixNumber(matrixN,num);
                System.out.println("数乘后的矩阵为：");
                printMatrix.printfMatrix(returnMatrixN);
                break;

                case 3:
                System.out.println("请输入第一个矩阵的行数和列数：");
                int row1=scan.nextInt();
                int col1=scan.nextInt();
                float[][] matrix1=makeMatrix.MakeMatrix(row1,col1);
                System.out.println("请输入第二个矩阵的列数：");
                int col2=scan.nextInt();
                float[][] matrix2=makeMatrix.MakeMatrix(col1,col2);
                float[][] returnMatrix=radeMatrix.radeMatrix12(matrix1,matrix2);
                System.out.println("相乘后的矩阵为：");
                printMatrix.printfMatrix(returnMatrix);
                break;

                case 4:
                System.out.println("请输入需要处理矩阵的行数与列数：");
                int row=scan.nextInt();
                int col=scan.nextInt();
                System.out.println("请输入需要处理的矩阵：");
                float[][] matrixR=makeMatrix.MakeMatrix(row,col);
                System.out.println("逆矩阵为：");
                printMatrix.printfMatrix(turnMatrix.returnMatrix(matrixR));
                break;

                case 5:
                System.out.println("请输入需要求逆矩阵的行数");
                int rowContrary=scan.nextInt();
                float[][] readMatrix=makeMatrix.MakeMatrix(rowContrary,rowContrary);
                float[][] returnContraraMatrix=contraryMatrix.contraryMatrixEnd(readMatrix);
                System.out.println("逆矩阵为：");
                printMatrix.printfMatrix(returnContraraMatrix);
                break;

                case 6:
                System.out.println("感谢使用");
                return;
            }
        }
    }
}
