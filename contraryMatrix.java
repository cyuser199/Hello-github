//由于能力有限，本代码仅实现最多9行9列的矩阵求逆运算
public class contraryMatrix {

    //生成n阶数的所有排列组合
    public static int[] sequenceMatrix(int n){
        int total = sequenceNumber(n);
        int[] returnSequence = new int[total];
        int counter = 0;
        
        for(int i = minSequence(n); i <= maxSequence(n); i++){
            int temp[] = new int[n];
            int temp1 = i;
            boolean valid = true;
            
            for(int j = 0; j < n; j++){
                if (temp1 == 0) {
                    valid = false;
                    break;
                }
                temp[j] = temp1 % 10;
                temp1 /= 10;
            }
            
            // 检查是否还有剩余数字
            if (temp1 != 0) {
                valid = false;
            }
            
            if(valid && realSequence(temp)){
                returnSequence[counter++] = i;
            }
        }
        
        // 如果实际数量少于预期，返回正确大小的数组
        if (counter < total) {
            int[] result = new int[counter];
            System.arraycopy(returnSequence, 0, result, 0, counter);
            return result;
        }
        
        return returnSequence;
    }

    //计算n的阶乘（为后续计算次数服务）
    public static int sequenceNumber(int n){
        int temp=1;
        for(;n>1;n--){
            temp*=n;
        }
        return temp;
    }

    //计算n位数的最小排列组合，为sequenceMatrix服务
    public static int minSequence(int n){
        int temp = 0;
        for(int i = 1; i <= n; i++){
            temp = temp * 10 + i;
        }
        return temp;
    }

    //计算n位数的最大排列组合，为sequenceMatrix服务
    public static int maxSequence(int n){
        int temp = 0;
        int current = n;
        for(int i = n; i > 0; i--){
            temp = temp * 10 + current;
            current--;
        }
        return temp;
    }

    //判断一个排列组合是否可用
    public static boolean realSequence(int[] sequence){
        int n = sequence.length;
        for(int i = 0; i < n; i++){
            if(sequence[i] == 0 || sequence[i] > n){
                return false;
            }
            for(int j = i + 1; j < n; j++){
                if(sequence[i] == sequence[j]){
                    return false;
                }
            }
        }
        return true;
    }

    //计算一个排列组合的逆序数
public static int contaryNumber(int n, int num) {
    int returnNum = 0;
    int[] digits = new int[n];
    int temp = num;
    
    // 将数字分解为数组
    for (int i = n - 1; i >= 0; i--) {
        digits[i] = temp % 10;
        temp /= 10;
    }
    
    // 计算逆序数
    for (int i = 0; i < n; i++) {
        for (int j = i + 1; j < n; j++) {
            if (digits[i] > digits[j]) {
                returnNum++;
            }
        }
    }
    return returnNum;
}
    
    //计算n阶矩阵的行列式
    public static float operationMatrix(float[][] matrix){
        float returnNum=0;
        int n = matrix.length;
        
        // 获取所有排列组合
        int[] sequences = sequenceMatrix(n);
        
        // 遍历所有排列
        for(int i = 0; i < sequences.length; i++){
            int sequence = sequences[i];
            int[] indices = new int[n];
            
            // 将排列数字分解为索引数组
            int temp = sequence;
            for(int j = n-1; j >= 0; j--){
                indices[j] = temp % 10 - 1; // 转换为0-based索引
                temp /= 10;
            }
            
            // 计算该项的值
            float term = 1.0f;
            for(int j = 0; j < n; j++){
                term *= matrix[j][indices[j]];
            }
            
            // 计算逆序数并确定符号
            int inverseCount = contaryNumber(n, sequence);
            if(inverseCount % 2 == 1){
                term = -term;
            }
            
            returnNum += term;
        }
        
        return returnNum;
    }
    
    // 计算代数余子式
    public static float algebraicCofactor(float[][] matrix, int row, int col) {
        int n = matrix.length;
        float[][] minor = new float[n-1][n-1];
        
        int minorRow = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int minorCol = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;
                minor[minorRow][minorCol] = matrix[i][j];
                minorCol++;
            }
            minorRow++;
        }
        
        float minorDet = operationMatrix(minor);
        return ((row + col) % 2 == 0) ? minorDet : -minorDet;
    }
    
    // 计算逆矩阵
    public static float[][] contraryMatrixEnd(float[][] matrix) {
        int n = matrix.length;
        float det = operationMatrix(matrix);
        
        // 检查矩阵是否可逆
        if (Math.abs(det) < 1e-10) {
            return null;
        }
        
        float[][] inverse = new float[n][n];
        float[][] adjugate = new float[n][n];
        
        // 计算伴随矩阵（代数余子式矩阵的转置）
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                adjugate[j][i] = algebraicCofactor(matrix, i, j);
            }
        }
        
        // 计算逆矩阵：伴随矩阵除以行列式
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inverse[i][j] = adjugate[i][j] / det;
            }
        }
        
        return inverse;
    }
}