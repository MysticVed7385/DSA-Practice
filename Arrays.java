import java.util.*;
public class Arrays {
    public static void update(int marks[]){
        for(int i=0; i<marks.length; i++){
            marks[i] = marks[i] + 1;
        }
    }

    public static int linearSearch(int numbers[], int key){
        for(int i=0; i< numbers.length; i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static int largest_smallestNumber(int numbers[]){
        int largest = Integer.MIN_VALUE; //-infinity
        int smallest = Integer.MAX_VALUE; //+infinity

        for(int i=0; i<numbers.length; i++){
            if(numbers[i] > largest){
                largest =  numbers[i];
            }
            if(numbers[i] < smallest){
                smallest = numbers[i];
            }
        }
        System.out.println("Largest element of array is " + largest);
        return smallest;
    }


    public static int binarySearch(int numbers[], int key){
        int start = 0;
        int end = numbers.length-1;

        while(start <= end){
            int mid = (start + end) /2;
            //comparisons
            if(numbers[mid] == key){
                return mid;
            }
            if(key > numbers[mid]){ //2nd half
                start = mid+1;
            }
            else{ //key < numbers[mid] -> 1st half
                 end = mid-1;
            }
        }
        return -1;
    }

    public static void Reverse(int numbers[]){
        int first = 0, last = numbers.length - 1;

        while(first < last){
            //swapping
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;

            first++;
            last--;
        }
    }

    public static void array_pairs(int numbers[]){
        int tp = 0;
        for(int i=0; i<numbers.length; i++){
            int curr = numbers[i];
            for(int j=i+1; j<numbers.length;  j++){
                System.out.print("(" + curr + "," + numbers[j] + ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("Total pairs in an array is: " + tp);
    }

    public static void printSubarrays(int numbers[]){
        int ts = 0;
        //start
        for(int i=0; i<numbers.length; i++){
            //end
            for(int j=i; j<numbers.length ; j++){
                //start to end
                for(int k=i; k<=j; k++){
                    System.out.print(numbers[k] + " ");
                }
                ts++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarrays of given arrays is: " + ts);
    }
    public static void main(String[] args) {
//        int marks[] = new int[100];
        Scanner sc = new Scanner(System.in);

//        int marks[] = {87,98,99};
//        update(marks);
//
//        //to print our marks
//        for(int i=0; i<marks.length; i++){
//            System.out.print(marks[i] + " ");
//        }
//        System.out.println();

        //Linear Search
//        int numbers[] = {2,4,6,8,10,12,14,16};
//        int key = 6;
//        int index = linearSearch(numbers, key);
//        if(index == -1){
//            System.out.println("Key not found");
//        } else{
//            System.out.println("Key found at index: " +index);
//        }

         //to find the largest number
//        int numbers[] = {45,28,67,97 ,98,23};
//        System.out.println("Smallest element in an array is: " + largest_smallestNumber(numbers));

        //Binary Search
//        int numbers[] = {2,4,6,8,10,12,14};
//        int key = 14;
//
//        System.out.println("Key found at index: " + binarySearch(numbers, key));

        //reverse an array
//        int numbers[] = {2,4,6,8,10,12};
//        Reverse(numbers);

        //print reverse array
//        for(int i=0; i<numbers.length; i++){
//            System.out.print(numbers[i] + " ");
//        }
//        System.out.println();

        //Pairs in an array
        int numbers[] = {2,4,6,8,10,12};
        array_pairs(numbers);

        //print subarrays
//        int numbers[] = {2,4,6,8,10};
//        printSubarrays(numbers);


    }
}
