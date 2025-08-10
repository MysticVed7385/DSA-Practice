import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;
import java.util.*;
import java.util.Scanner;

public class Strings {
    public static void printLetters(String str){
        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }

    public static boolean isPalindrome(String str){
        int n = str.length();
        for(int i=0; i<n/2; i++){
            if(str.charAt(i) != str.charAt(n-1-i)){
                return false;  //not a palindrome
            }
        }
        return true; // palindrome
    }

    public static float shortestPath(String path){
        int x=0, y=0;
        for(int i=0; i<path.length(); i++){
            char dir = path.charAt(i);
            //north
            if (dir == 'N') {
                y++;
            }
            //south
            else if(dir == 'S'){
                y--;
            }
            //east
            else if(dir == 'E'){
                x++;
            }
            //west
            else{
                x--;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (float) Math.sqrt(X2+Y2);
    }

    public static String subString(String str, int si, int ei){
        String substr = "";
        for(int i=si; i<ei; i++){
            substr += str.charAt(i);
        }
        return substr;
    }

    public static String toUpperCase(String str){
        StringBuilder sb = new StringBuilder(""); //empty string
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for(int i=1; i<str.length(); i++){
            if(str.charAt(i) == ' ' && i < str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else{
                sb.append(str.charAt(i));
            }
        }

        return sb.toString(); //converts sb to string
    }

    public static String toCompress(String str){
        StringBuilder sb = new StringBuilder("");
        for(int i=0; i<str.length(); i++){
            Integer count = 1;
            while(i < str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            sb.append(str.charAt(i));
            if(count > 1){
                sb.append(count.toString());
            }
        }
        return sb.toString();
    }

    public static String printVowels(String str){
        Integer count = 0;

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        return count.toString();
    }
    public static void main(String[] args) {
//        String str = "vedant";
//        String str2 = "Vedant"; // cannot be change-> String are IMMUTABLE
//
        Scanner sc = new Scanner(System.in);
//        String name = sc.next();
//        System.out.println(name);
//        String name1 = sc.nextLine();
//        System.out.println(name1);

//        String name = "Shraddha Khapra";
//        System.out.println(name.length());
//
//        //concatenation
//        String firstName = "Vedant";
//        String lastName = "Hage";
//        String fullName = firstName + " " + lastName;

        //charAt method
//        System.out.println(fullName.charAt(0));

//        printLetters(fullName);

//        String name = "vedant";
//        System.out.println(isPalindrome(name));

//        String path = "WNSSEENEWNSSSS";
//        System.out.println(shortestPath(path));

//        String s1 = "Tony";
//        String s3 = new String("Tony");
//
//
////        if(s1 == s3){
////            System.out.println("equal");
////        } else{
////            System.out.println("not equal");
////        }
//
//        if(s1.equals(s3)){
//            System.out.println("equal");
//        } else{
//            System.out.println("not equal");
//        }


//        String str = "   HelloWorld   ";
//        System.out.println(str.substring(0,4));
//        System.out.println(subString(str, 0, 4));

//        System.out.println(str.toLowerCase());
//        System.out.println(str.toUpperCase());
//        System.out.println(str.trim());
//        System.out.println(str.concat(" Vedant"));

//        String fruits[] = {"apple", "mango", "pineapple", "banana"};
//        String largest = fruits[0];
//
//        for(int i=1; i<fruits.length; i++){
//            if(largest.compareTo(fruits[i]) <0){
//                largest = fruits[i];
//            }
//        }
//        System.out.println(largest);

//        StringBuilder sb = new StringBuilder("HW");
//        for(char ch = 'a'; ch <= 'z'; ch++){
//            sb.append(ch);
//        }
//        System.out.println(sb.length());

//        String str = "hello vedant, goodmorning";
//        System.out.println(toUpperCase(str));

//        String str = "abcd";
//        System.out.println(toCompress(str));

//        System.out.println("Enter the string: ");
//        System.out.println(printVowels(sc.next()));

//        String str="ShradhaDidi";
//        String str1="ApnaCollege";
//        String str2="ShradhaDidi";
//        System.out.println(str.equals(str1) +" "+str.equals(str2));

        String str = "ApnaCollege".replace("l","");
        System.out.println(str);

        StringBuffer sb = new StringBuffer("Hello");
        sb.append("Java");  //now original string is changed from "Hello" to "HelloJava"
        System.out.println(sb);
    }
}
