import java.util.*;
public class Matrices {
    public static void search(int matrix[][]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0; i< matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j] > largest ){
                    largest = matrix[i][j];
                }
                if(matrix[i][j] < smallest){
                    smallest = matrix[i][j];
                }
            }

        }
        System.out.println("Largest element in matrix is: " + largest);
        System.out.println("Smallest element in matrix is: " + smallest);

    }

    public static void printSpiral(int matrix[][]){
        int sR = 0;
        int eR = matrix.length-1;
        int sC = 0;
        int eC = matrix[0].length-1;

        while(sR <= eR && sC <= eC){
            //top
            for(int j=sC; j<=eC; j++){
                System.out.print(matrix[sR][j] + " ");
            }

            //right
            for(int i=sR+1; i<=eR; i++){
                System.out.print(matrix[i][eC] + " ");
            }

            //bottom
            for(int j=eC-1; j>=sC; j--){
                if(sR == eR){
                    break;
                }
                System.out.print(matrix[eR][j] + " ");
            }

            //left
            for(int i=eR-1; i>= sR+1; i--){
                if(sC == eC){
                    break;
                }
                System.out.print(matrix[i][sC] + " ");
            }

            sR++;
            eR--;
            sC++;
            eC--;
        }
        System.out.println();
    }

    public static int diagonalSum(int matrix[][]){
        int sum = 0;
        //brute force approach - T.C - O(n^2);
//        for(int i=0; i< matrix.length; i++){
//            for(int j=0; j< matrix[0].length; j++){
//                //primary diagonal
//                if(i == j){
//                    sum += matrix[i][j];
//                }
//
//                //secondary diagonal
//                if((i+j) == matrix.length-1){
//                    sum += matrix[i][j];
//                }
//            }
//        }

        for(int i=0; i<matrix.length; i++){
            //primary diagonal
            sum += matrix[i][i];

            //secondary diagonal - (i+j) = n-1 --> j = n-1-i;
            if(i != matrix.length-1-i){
                sum += matrix[i][matrix.length-1-i];
            }
        }
        return sum;
    }

    public static boolean staircaseSearch(int matrix[][], int key){
        int row = matrix.length-1;
        int col = 0;

        while(col < matrix[0].length && row >=0){
            if(key == matrix[row][col]){
                System.out.print("Key found at (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]){
                row--;
            }
            else{
                col++;
            }
        }
        System.out.println("Key not found");
        return false;
    }
    public static void main(String[] args) {
//        int matrix[][] = new int [3][3];
//        int n = matrix.length;
//        int m = matrix[0].length;
//
//
//        Scanner sc = new Scanner(System.in);
//
//        //input data in matrix
//        for(int i=0; i<n; i++){
//            for(int j=0; j<m; j++){
//                matrix[i][j] = sc.nextInt();
//            }
//        }
//
//        //print matrix
//        for(int i=0; i<n; i++){
//            for(int j=0; j<m; j++){
//                System.out.print(matrix[i][j] + " ");
//            }
//            System.out.println(); //next line
//        }
//
//        search(matrix);

//        int matrix [][] = {{1,2,3},
//                            {4,5,6},
//                            {7,8,9}};
//
//        printSpiral(matrix);

//        int matrix[][] = {{1,2,3},
//                {4,5,6}, {7,8,9}};
//
//        System.out.println(diagonalSum(matrix));

        int matrix[][] = {{10,20,30,40},
                {15,25,35,45},
                {27,29,37,48},
                {32,33,39,50}};

        int key = 25;

        System.out.println(staircaseSearch(matrix, key));

    }
}
