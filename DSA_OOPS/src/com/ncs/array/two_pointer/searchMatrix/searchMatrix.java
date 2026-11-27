import java.util.Scanner;

class searchMatrix {

    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;        //row
        int n = matrix[0].length;     //column

        System.out.println("m : "+m+" n : "+n);

        int left = 0;
        int right = m * n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;   //avoid overflow issue

            System.out.println("Mid : "+mid);

            // Convert 1D index into 2D row and column
            int row = mid / n;
            int col = mid % n;

            if (matrix[row][col] == target) {
                return true;
            } 
            else if (matrix[row][col] < target) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);

        // Number of rows and columns
        int m = 3;/* sc.nextInt(); */
        int n = 4;/* sc.nextInt(); */

        // Input matrix
        int[][] matrix = {{1,2,4,8},{10,11,12,13},{14,20,30,40}};

        /* for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        } */

        // Target element
        int target = 10;/* sc.nextInt();
 */
        searchMatrix obj = new searchMatrix();

        boolean result = obj.searchMatrix(matrix, target);

        System.out.println(result);

        // sc.close();
    }
}