import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //print helloworld 100 times using loops
//        int counter = 0;
//        while(counter < 10){
//            System.out.println("Hello World");
//            counter++;
//        }
//        System.out.println("Hello World is printed 10 times");

        //print number from 1 to 10 using while loop
//        int counter = 1;
//        while(counter <= 10){
//            System.out.print(counter + " ");
//            counter++;
//        }
//        System.out.println();

        //print numbers from 1 to n using while loop
//        System.out.println("Enter the number: ");
//        int n = sc.nextInt();
//        int counter = 1;
//        while(counter <= n){
//            System.out.print(counter + " ");
//            counter++;
//        }
//        System.out.println();

        //print sum of first n natural numbers
//        System.out.println("Enter the number: ");
//        int num = sc.nextInt();
//        int sum = 0;
//        int counter = 1;
//        while(counter <= num){
//            sum += counter; //sum = sum + counter;
//            counter++;
//        }
//        System.out.println("Sum of first n natural number is: " +sum);

        //printing helloworld 10 times using for loop
//        for(int i=1; i<=10 ;i++){
//            System.out.println("HelloWorld");
//        }

//        System.out.println("Enter n: ");
//        int n = sc.nextInt();
//        int sum = 0;
//        for(int i=1; i<=n; i++){
//            sum += i; //sum = sum + i;
//        }
////        System.out.println("Sum is: " +sum);

//        for(int i=1; i<=4; i++){
//            System.out.println("****");
//        }

        //print reverse of a number
//        System.out.println("Enter the number: ");
//        int n = sc.nextInt();
//        while(n>0){
//            int lastdigit = n % 10; //lastdigit is found
//            System.out.print(lastdigit);
//            n /= 10; //lastdigit is removed  (n = n / 10)
//        }

//        System.out.println("Enter the number: ");
//        int n = sc.nextInt();
//        int rev = 0;
//        while(n>0){
//            int lastDigit = n % 10;
//            rev = (rev*10) + lastDigit;
//            n /= 10;
//
//        }
//        System.out.println("Reverse of a number is: " +rev);

        //do-while loop
//        int counter = 1;
//        do{
//            System.out.println("Hello World");
//            counter++;
//        } while(counter <= 10);

//        for(int i=1; i<=5; i++){
//            if(i == 3){
//                break;
//            }
//            System.out.println(i+ " ");
//        }
//        System.out.println("I am out of loop");

//        do{
//            System.out.println("Enter the number: ");
//            int n = sc.nextInt();
//            if(n % 10 == 0){
//                continue;
//            }
//            System.out.println(n);
//        } while(true);


//        for(int i =1; i<=5; i++){
//            if(i == 4){
//                continue;
//            }
//            System.out.println(i);
//        }

//        do{
//            System.out.println("Enter the number:");
//            int n = sc.nextInt();
//            if(n % 10 == 0){
//                continue;
//            }
//            System.out.println(n);
//        } while(true);

        //check whether the number is prime or not
//        System.out.println("Enter the number: ");
//        int n = sc.nextInt();
//
//        if(n == 2){
//            System.out.println("n is prime");
//        } else{
//            boolean isPrime = true;
//            for(int i=2; i<=Math.sqrt(n); i++){  ---> i <= n-1
//                if(n % i == 0){ //n is a multiple of i (i != 1 or n)
//                    isPrime = false;
//                }
//            }
//            if (isPrime == true) {
//                System.out.println("n is prime");
//            } else{
//                System.out.println("n is not prime");
//            }
//        }

        //program that reads integers and print even and odd integers sum
//        int choice;
//        int sumEven = 0;
//        int sumOdd = 0;
//
//        do {
//            System.out.println("Enter integers: ");
//            int num = sc.nextInt();
//
//            if(num % 2 ==0){ //even
//                sumEven += num;
//            } else{
//                sumOdd += num;
//            }
//
//            System.out.println("Do you want to continue? Press 1 for yes or 0 for no");
//            choice = sc.nextInt();
//        } while(choice == 1);
//
//        System.out.println("Sum of even integers: " +sumEven);
//        System.out.println("Sum of odd integers: " +sumOdd);

        //program to find factorial
//        System.out.println("Enter the number: ");
//        int num = sc.nextInt();
//        int fact = 1;
//        for(int i=1; i<=num; i++){
//            fact *= i;
//        }
//        System.out.println("Factorial of a given number is: " +fact);

        //program to find multiplication table of N
//        System.out.println("Enter the number: ");
//        int n = sc.nextInt();
//
//        for(int i=1; i<= 10; i++){
//            int mul = n * i;
//            System.out.print(mul + " ");
//        }

        //printed star  pattern using for loop
//        for(int i=1; i<=4; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print("*");
//            }
//            System.out.println(); //next line
//        }

        //printed star  pattern using while loop
//        int i=1;
//        while(i<=4){
//            int j = 1;
//            while(j<=i){
//                System.out.print("*");
//                j++;
//            }
//            System.out.println();
//            i++;
//        }

        //printed star  pattern using do-while loop
//        int i=1;
//        do{
//            int j=1;
//            do{
//                System.out.print("*");
//                j++;
//            }while(j<=i);
//            i++;
//            System.out.println();
//        }while(i<=4);


        //inverted star pattern using for loop
//        int n=10 ;
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=n-i+1; j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

        //half pyramid pattern using for loop
//        int n=4;
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }

        //character pattern
//        char ch = 'A';
//        int n=5;
//        for(int i=1; i<=n; i++){
//            for(int chars =1; chars<=i; chars++){
//                System.out.print(ch);
//                ch++;
//            }
//            System.out.println();
//        }

        //above pattern using while and do-while loop
//        char ch = 'A';
//        int n=5;
//        int i=1;
//        while(i<=n){
//            int chars = 1;
//            while(chars<=i){
//                System.out.print(ch);
//                ch++;
//                chars++;
//            }
//            i++;
//            System.out.println();
//        }

        //using do-while loop
//        char ch = 'A';
//        int n = 4;
//        for(int i=1; i<=n; i++){
//            for(int chars=1; chars<=i; chars++){
//                System.out.print(ch);
//                ch++;
//            }
//            System.out.println();
//        }


        //while loop
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        int sum = 0;
        int counter  = 1;
        while (counter <= num){
            sum += counter;
            counter++;
        }
        System.out.println("Sum of first n natural numbers is " + sum);
        //for loop
        //do-while loop
    }
}
