import java.net.InetSocketAddress;
import java.util.*;

public class StackB {
//    static class Stack{
//        static ArrayList<Integer> list = new ArrayList<>();
//        public static boolean isEmpty(){
//            return list.size() == 0; //list is empty - true if not then false
//        }
//
//        //push - O(1)
//        public static void push(int data){
//            list.add(data);
//        }
//
//        //pop - O(1)
//        public static int pop(){
//            if(isEmpty()){
//                return -1;
//            }
//            int top = list.get(list.size()-1); //last index of arraylist
//            list.remove(list.size()-1);
//            return top;
//        }
//
//        //peek - O(1)
//        public static int peek(){
//            if(isEmpty()){
//                return -1;
//            }
//            return list.get(list.size()-1);
//        }
//    }

//    static class Node{
//        int data;
//        Node next;
//
//        Node(int data){
//            this.data = data;
//            this.next = null;
//        }
//    }
//    static class Stack{
//        static Node head = null;
//
//        public static boolean isEmpty(){
//            return head == null;
//        }
//
//        //push
//        public static void push(int data){
//            Node newNode = new Node(data);
//            if(isEmpty()){
//                head = newNode;
//                return;
//            }
//            newNode.next = head;
//            head = newNode;
//        }
//
//        //pop
//        public static int pop(){
//            if(isEmpty()){
//                return -1;
//            }
//            int top = head.data;
//            head = head.next;
//            return top;
//        }
//
//        //peek
//        public static int peek(){
//            if(isEmpty()){
//                return -1;
//            }
//            return head.data;
//        }
//    }
    public static void pushAtBottom(Stack<Integer> s, int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static String reverseString(String str){
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx < str.length()){
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()){
            result.append(s.pop());
        }

        return result.toString();
    }

    public static void reverseStack(Stack<Integer> s){
        //base case
        if(s.isEmpty()){
            return;
        }

        int top = s.pop();
        reverseStack(s);
        pushAtBottom(s, top);
    }

    public static void printStack(Stack<Integer> s){
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }

    public static void stockSpan(int stocks[], int span[]){
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);

        for(int i=1; i< stocks.length; i++){
            int currPrice = stocks[i];
            while(!s.isEmpty() && stocks[s.peek()] <=  currPrice){
                s.pop();
            }
            if(s.isEmpty()){
                span[i] = i+1;
            } else{
                int prevHigh = s.peek();
                span[i] = i-prevHigh;
            }
            s.push(i);
        }
    }
    public static int[] nextGreater(int arr[]){
        int result[] = new int[arr.length];
        for(int i=0; i<arr.length; i++){
            boolean found = false;
            for(int j=i+1; j<arr.length; j++){
                if(arr[j] > arr[i]){
                    result[i] = arr[j];
                    found = true;
                    break;
                }
            }
            if(!found){
                result[i] = -1;
            }
        }
        return result;
    }

    public static int[] nxtGreater(int arr[]){
        Stack<Integer> s = new Stack<>();
        int nextGreater[] = new int[arr.length];

        for(int i=arr.length-1; i>=0; i--){
            //while loop
            while(!s.isEmpty() && arr[s.peek()] <= arr[i]){
                s.pop();
            }

            //if-else
            if(s.isEmpty()){
                nextGreater[i] = -1;
            } else{
                nextGreater[i] = arr[s.peek()];
            }

            //push in s
            s.push(i);
        }
        return nextGreater;
    }

    public static boolean isValid(String str){
        Stack<Character> s = new Stack<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);

            if(ch == '(' || ch == '{' || ch == '['){ //opening
                s.push(ch);
            }else { //closing
                 if(s.isEmpty()){ //")))"
                     return false;
                 }
                 //pair forming
                 if((s.peek() == '(' && ch == ')') //()
                     ||(s.peek() == '{' && ch == '}') //{}
                     ||(s.peek() == '[' && ch == ']') ){ //[]
                        s.pop();
                 } else {
                     return false;
                 }
            }
        }
        if(s.isEmpty()){
            return true; //string is valid
        } else{
            return false; //string is invalid
        }
    }

    public static boolean isDuplicate(String str){
        Stack<Character> s = new Stack<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            //closing
            if(ch == ')'){
                int count = 0;
                while(s.peek() !=  '('){
                    s.pop();
                    count++;
                }
                if(count < 1){
                    return true; //duplicate exists
                } else{
                    s.pop(); //opening pair
                }
            } else{
                //opening
                s.push(ch);
            }
        }
        return false;
    }

    public static void maxArea(int arr[]){
        int maxArea = 0;
        int nsl[] = new int[arr.length];
        int nsr[] = new int[arr.length];

        //Next Smaller Right
        Stack<Integer> s = new Stack<>();

        for(int i=arr.length-1; i>=0; i--){
            while(!s.isEmpty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i] = arr.length;
            } else {
                nsr[i] = s.peek(); // top element's index
            }
            s.push(i);
        }

        //Next Smaller Left
        s = new Stack<>();

        for(int i=0; i< arr.length; i++){
            while(!s.isEmpty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i] = -1;
            } else {
                nsl[i] = s.peek(); //top element's index
            }
            s.push(i);
        }

        //Current Area: width: j-i-1: nsr[i]-nsl[i]-1
        for(int i=0; i<arr.length; i++){
            int height = arr[i];
            int width = nsr[i] - nsl[i] - 1;
            int currArea = height * width;
            maxArea = Math.max(currArea, maxArea);
        }
        System.out.println("Maximum Rectangular Area in Histogram: " + maxArea);
    }

    public static int trappingRainwater(int height[]){
        int n = height.length;
        //calculate left max boundary array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1; i<n; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }
        //calculate right max boundary array
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }

        int trappedWater = 0;
        for(int i=0; i<n; i++){
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            trappedWater += waterLevel - height[i];
        }
        return trappedWater;
    }
    public static void main(String[] args) {
//        Stack s = new Stack();
//        Stack<Integer> s = new Stack<>();
//        s.push(1);
//        s.push(2);
//        s.push(3);

//        while (!s.isEmpty()){
//            System.out.println(s.peek());
//            s.pop();
//        }
//        pushAtBottom(s, 4);
//        while (!s.isEmpty()){
//            System.out.println(s.pop());
//        }

//        String str = "HelloWorld";
//        System.out.println(reverseString(str));
//        Stack<Integer> s = new Stack<>();
//        s.push(1);
//        s.push(2);
//        s.push(3);
//
//        reverseStack(s);
//        printStack(s);

//        int stocks[] = {100, 80, 60, 70, 60, 85, 100};
//        int span[] = new int[stocks.length];
//        stockSpan(stocks, span);
//
//        for(int i=0; i<span.length; i++){
//            System.out.println(span[i] + " ");
//        }
//        int arr[] = {6, 8, 0, 1, 3};
//        int result[] = nxtGreater(arr);
//
//        for(int i=0; i<result.length; i++){
//            System.out.print(result[i] + " ");
//        }
//        System.out.println();

//        String str = "((){[]} )";
//        System.out.println(isValid(str));

//        String str = "((a+b))"; //true
//        String str2 = "((a-b) + (c-d))"; // false
//        System.out.println(isDuplicate(str2));

//        int arr[] = {2, 1, 5, 6, 2, 3}; //heights in histogram
//        maxArea(arr);

        int height[] = {7,0,4,2,5,0,6,4,0,5};
        System.out.println(trappingRainwater(height));

    }
}
