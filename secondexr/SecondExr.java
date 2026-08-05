package secondexr;

public class SecondExr {
    private static double findSumElMatrix(int[][] matrix) {
        if (matrix == null) {
            return -1;
        }
        int n = matrix.length;
        int sum = 0;
        int count = 0;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++) {
                if ((i > j) && (j < n - i -1)) {
                    sum+=matrix[i][j];
                    count++;
                } 
            }
        }
        return (count == 0)? -1.0 : (double) sum/ count;
    }
    
    public static void main(String[] args) {
            int[][] matrix = {
            {1, 2, 3, 4, 5},
            {6, 7, 8, 9, 10},
            {11, 12, 13, 14, 15},
            {16, 17, 18, 19, 20},
            {21, 22, 23, 24, 25}
        };
        System.out.println(findSumElMatrix(matrix));
    }
}
