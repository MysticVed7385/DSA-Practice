import java.util.*;
public class JavaBasics_Funtions {
    public static void print_Helloworld(){
        System.out.println("Hello World");
        System.out.println("Hello World");
        System.out.println("Hello World");

    }

    public static int printSum(int num1, int num2){ //parameters or formal parameters
        int sum = num1 + num2;
        return sum;
    }

    public static void swap(int a, int b){
        //swap
        int temp = a;
        a = b;
        b = temp;

    }

    public static int calculateProduct(int a, int b){
        int prod = a * b;
        return prod;
    }

    public static int factorial(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact *= i;
        }
        return fact;
    }

    public static int binCoeff(int n, int r){
        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int nmr_fact = factorial(n-r);
        int binoco = (n_fact / (r_fact * nmr_fact));
        return binoco;
    }

//    public static int sum(int a, int b){
//        return a+b;
//    }
//
//    public static int sum(int a, int b, int c){
//        return a+b+c;
//    }

    public static int sum(int a, int b){
        return a+b;
    }

    public static float sum(float a, float b) {
        return a+b;
    }

    //only for n>=2
//    public static boolean isPrime(int n){
//        //corner cases
//        if(n == 2){
//            return true;
//        }
//
//        for(int i=2; i<=(n-1); i++){
//            if(n % i == 0){
//                return false;
//            }
//        }
//        return true;
//    }

    public static boolean isPrime(int n){
        //corner cases
        if(n == 2){
            return true;
        }
        for(int i=2; i<=Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }

    public static void primesInRange(int n){
        for(int i=2; i<=n; i++){
            if(isPrime(i)){//true
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void binToDec(int binNum){
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;

        while(binNum > 0){
            int lastDigit = binNum % 10;
            decNum += (lastDigit * (int) Math.pow(2,pow));
            pow++;
            binNum /= 10;
        }
        System.out.println("Decimal of " + myNum + " = " + decNum);

    }

    public static void decToBin(int decNum){
        int myNum = decNum;
        int pow = 0;
        int binNum = 0;

        while(decNum > 0){
            int rem = decNum % 2;
            binNum += (rem * (int)Math.pow(10, pow));
            pow++;
            decNum /= 2;
        }
        System.out.println("Binary of " + myNum + " = " + binNum);
    }

    public static void averageOfThree(int a, int b, int c){
        int avg = (a + b + c)/3;
        System.out.println("Average of three numbers is " + avg);
    }

    public static boolean isEven(int n){
        if(n % 2 == 0){ //no. is even
            return true;
        }
        return false;
    }

    public static void isPalindrome(int n){
        int rev = 0;
        int myNum = n;
        while(n>0){
            int lastDigit = n % 10;  //lastdigit is found
            rev = ((rev*10) + lastDigit);
            n /= 10;  //lastdigit is removed
        }
        if(rev == myNum){
            System.out.println("Number is palindrome");
        } else{
            System.out.println("Number is not palindrome");
        }
    }

    public static void sumOfDigits(int n){
        int sum = 0;
        while(n>0){
            int lastDigit = n % 10;
            sum += lastDigit;
            n /= 10;
        }

        System.out.println("Sum of digits of an integer is: " +sum);
    }

    public static int myMax(int a, int b){
        if(a>b){
            return a;
        }
        return b;
    }
    public static void main(String[] args) {
//        print_Helloworld(); //function call
        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        System.out.println("Sum is: " + printSum(a,b)); //arguments or actual parameter

//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        System.out.println("Product of a and b is: " + calculateProduct(a,b));

//        System.out.println("Factorial is: " + factorial(5));
//        System.out.println(binCoeff(5,2));

//        System.out.println(sum(52,74));
//        System.out.println(sum(52,74,56));
//        System.out.println(sum(5,6));
//        System.out.println(sum(4.5f,6.5f));

        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        primesInRange(n);

//        binToDec(10100011);
//        decToBin(125);
//        averageOfThree(15,12,45);
//        System.out.println("Enter the number: ");
//        int num = sc.nextInt();
//        System.out.println(isEven(num));
//        isPalindrome(12321);
//        sumOfDigits(1432);
//        System.out.println(myMax(45,75));
    }
}
