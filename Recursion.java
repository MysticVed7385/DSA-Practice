public class Recursion {
    public static void printDec(int n){
        //base case
        if(n == 1){
            System.out.println(n);
            return;
        }
        //working
        System.out.print(n + " ");
        printDec(n-1);
    }

    public static void printAsc(int n){
        //base case
        if(n == 1){
            System.out.print(n + " ");
            return;
        }

        //function calling
        printAsc(n-1);
        System.out.print(n + " ");
    }

    public static int factorial(int n){
        //base case
        if(n == 0){
            return 1;
        }

        int fn = n * factorial(n-1);
        return fn;
    }

    public static int sumOFn(int n){
        //base case
        if(n == 1){
            return 1;
        }

        int sum = n + sumOFn(n-1);
        return sum;
    }

    public static int fibonacci(int n){
        //base cases
        if(n == 0 || n == 1){
            return n;
        }
        int fibn = fibonacci(n-1) + fibonacci(n-2);

        return fibn;
    }

    public static boolean isSorted(int arr[], int i){
        //base case
        if(i == arr.length-1){
            return true;
        }

        if(arr[i] > arr[i+1]){
            return false;
        }

        return isSorted(arr, i+1);
    }

    public static int firstOccur(int arr[], int key, int i){
        //base case
        if(i == arr.length ){
            return -1; // key not found
        }

        if(arr[i] == key){
            return i;
        }

        return firstOccur(arr, key, i+1);
    }

    public static int lastOccur(int arr[], int key, int i){
        //base case
        if(i == arr.length){
            return -1;
        }
        //look forward
        int isFound = lastOccur(arr, key, i+1);
        if(isFound == -1 && arr[i] == key){
            return i;
        }
        return isFound;
    }

    public static int power(int x, int n){
        //base case
        if(n == 0){
            return 1;
        }

        return x * power(x,n-1);

    }

    public static int powerOptimized(int x, int n){
        //base case
        if(n == 0){
            return 1;
        }

        //TC = O(logn)
        int halfPower = powerOptimized(x, n/2);
        int halfPowerSq = halfPower * halfPower;

        //int halfPowerSq = powerOptimized(x, n/2) * powerOptimized(x, n/2);  //TC = O(n)

        //if n is odd
        if(n % 2 != 0){
            halfPowerSq = x * halfPowerSq;
        }

        return halfPowerSq;

    }

    //Tiling problem
    public static int tilingProblem(int n){
        //base case
        if(n == 0 || n == 1){
            return 1;
        }

        //vertically + horizontally -> total no. of ways
        return tilingProblem(n-1) + tilingProblem(n-2);
    }

    public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean map[]){
        //base case
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        //kaam
        char currChar = str.charAt(idx);
        if(map[currChar - 'a'] == true){ // currChar - 'a' --> finds index
            //duplicates - not include in the string
            removeDuplicates(str, idx+1, newStr, map);
        } else{
            //not duplicates  - include in the string
            map[currChar - 'a'] = true;
            removeDuplicates(str, idx+1, newStr.append(currChar ), map);
        }
    }

    public static int friendsPairing(int n){ //n - total no. of friends
        //base case
        if(n == 1 || n == 2){
            return n;
        }
        //kaam
//        int fnm1 = friendsPairing(n-1);
//        int fnm2 = (n-1) * friendsPairing(n-2);
//        int totWays = fnm1 + fnm2;
//        return totWays;
        return friendsPairing(n-1) + (n-1) * friendsPairing(n-2);
    }

    public static void printBinaryStrings(int n, int lastPlace, String newStr){
        //base case
        if(n == 0){
            System.out.println(newStr);
            return;
        }
        //kaam
        printBinaryStrings(n-1,0, newStr+"0");
        if(lastPlace == 0){
            printBinaryStrings(n-1,1, newStr+"1");
        }

    }

    public static int printIndices(int arr[], int i, int key){
        //base case
        if(i == arr.length){
            return -1;
        }
        //kaam
        if(arr[i] == key){
            System.out.print(i + " ");
        }

        return printIndices(arr, i+1, key);
    }

    static String digits[] = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

    public static void printDigits(int n){
        if(n == 0){
            return;
        }

        int lastDigit = n % 10; //last digit is found
        printDigits(n/10); // last digit is removed
        System.out.print(digits[lastDigit] + " ");
    }

    public static int stringLength(String s){
        if(s.length() == 0){
            return 0;
        }
        return stringLength(s.substring(1)) +1;
    }

    public static int countSub(String str, int i, int j, int n){
        //base case
        if(n <= 0 || n == 1){
            return n;
        }
        //kaam
        int res = countSub(str, i+1, j, n-1) +
                  countSub(str, i, j-1, n-1) -
                  countSub(str, i+1, j-1, n-2);
        if(str.charAt(i) == str.charAt(j)){
            res++;
        }
        return res;
    }

    public static void towerOfHanoi(int n, String src, String helper, String dest){
        //base case
        if(n == 1){
            System.out.println("transfer disk " +n+ " from " + src + " to " + dest);
            return;
        }

        towerOfHanoi(n-1, src, dest, helper);
        System.out.println("transfer disk " +n+ " from " + src + " to " + dest);
        towerOfHanoi(n-1, helper, src, dest);
    }
    public static void main(String[] args) {
//        printDec(10);
//        printAsc(10);
//        System.out.println("factorial of n is " + factorial(5 ));
//        System.out.println("Sum of first n natural numbers is: " + sumOFn(10));

//        System.out.println("Fibonacci of n is: " + fibonacci(25));
//        int arr[] = {1,4,2,5,3,6};
//        System.out.println(isSorted(arr, 0));

        int arr[] = {5,5,5,5,5};
        int key = 5;
//        System.out.println("Index of key which occurs first is: " + firstOccur(arr, key, 0));
//        System.out.println("Index of key which occurs last is: " + lastOccur(arr, key, 0));
//        System.out.println(power(2 ,10));
//        System.out.println(powerOptimized(2 ,20));
//        System.out.println(tilingProblem(5));
//        String str = "manjushahage";
//        removeDuplicates(str, 0,new StringBuilder(""), new boolean[26]);

//        System.out.println(friendsPairing(4));
//        printBinaryStrings(3,0, "");
//        int array[] = {3,2,4,5,6,2,7,2,2};
//        printIndices(array, 0, 2);


//        printDigits(2034);
//        System.out.println();//next line

//        System.out.println(stringLength("Vedant"));
//        String str = "abcab";
//        int n = str.length();
//        System.out.println(countSub("abcab", 0,n-1,n ));

//        towerOfHanoi(4 , "S", "H", "D");
    }
}
