import java.lang.reflect.Array;
import java.util.ArrayList;

public class Arraylist {
    public static void swap(ArrayList<Integer> list, int idx1, int idx2){
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
    }

//    public static int storeWater(ArrayList<Integer> height){
//        int maxWater = 0;
//
//        //brute force approach
//        for(int i=0; i< height.size(); i++){
//            for(int j=i+1; j< height.size(); j++){
//                int ht = Math.min(height.get(i), height.get(j));
//                int wt = j-i;
//                int currWater = ht*wt;
//                maxWater = Math.max(currWater, maxWater);
//            }
//        }
//        return maxWater;
//    }

    //2 pointer approach
    public static int storeWater(ArrayList<Integer> height){
        int maxWater = 0;
        int lp = 0;
        int rp = height.size()-1;

        while(lp < rp){
            int ht = Math.min(height.get(lp), height.get(rp));
            int width = rp-lp;
            int currWater = ht * width;
            maxWater = Math.max(currWater, maxWater);
            if(height.get(lp) < height.get(rp)){
                lp++;
            } else{
                rp--;
            }
        }

        return maxWater;
    }

//    public static void pairSum(ArrayList<Integer> list, int target){
//        //brute force approach
//        for(int i=0; i< list.size(); i++){
//            for(int j=i+1; j< list.size(); j++){
//                if(list.get(i) + list.get(j) == target){
//                    System.out.println("(" + list.get(i) + ","  + list.get(j) + ")");
//                }
//            }
//        }
//        System.out.println("No pairs exists");
//    }

    //2-pointer approach
    public static boolean pairSum(ArrayList<Integer> list , int target){
        int lp = 0;
        int rp = list.size()-1;

        while(lp < rp){
            if(list.get(lp) + list.get(rp) == target){
                return true;
            }
            if(list.get(lp) + list.get(rp) < target){
                lp++;
            } else {
                rp--;
            }
        }
        return false;
    }

    public static boolean pairSum2(ArrayList<Integer> list, int target){
        int bp = -1;
        int n = list.size();
        for(int i=0; i<list.size(); i++){
            if(list.get(i) > list.get(i+1)){  //breaking point
                bp = i;
                break;
            }
        }

        int lp = bp+1;
        int rp = bp;

        while(lp != rp){
            //case 1
            if(list.get(lp) + list.get(rp) == target){
                return true;
            }
            //case 2
            if(list.get(lp) + list.get(rp) > target){
                rp = (n + rp -1) % n;
            }
            else {
                lp = (lp + 1) % n;
            }
        }

        return false;
    }

    public static boolean monotone(ArrayList<Integer> nums){
        for(int i=0; i<nums.size()-1; i++){
            if(nums.get(i) < nums.get(i+1)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        //It is a part of Java Collection Framework
//        ArrayList<Integer> list = new ArrayList<>(); //stores Integer data
//        ArrayList<Float> list2 = new ArrayList<>(); //stores Float data
//        ArrayList<Character> list3 = new ArrayList<>(); //stores Character data

        //Add operation - T(1)
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(4);
//        System.out.println(list);

//        list.add(5);
//        list.add(1,8);
//        System.out.println(list);
//        System.out.println(list.size());

//        System.out.print(list.reversed() + " ");


        //get operation - T(1)
//        int ele = list.get(2);
//        System.out.println(ele);

        //Remove element operation - T(n)
//        list.remove(2);
//        System.out.println(list);

        //Set element at index
//        list.set(3,7);
//        System.out.println(list);

        //Contains Element
//        System.out.println(list.contains(4));
//        System.out.println(list.contains(13));

//        list.add(2);
//        list.add(5);
//        list.add(9);
//        list.add(3);
//        list.add(6);

//        int max = Integer.MIN_VALUE;
//        for(int i=0; i<list.size(); i++){
//            if(max < list.get(i)){
//                max = list.get(i);
//            }
//        }
//        System.out.println("Maximum in an Arraylist is: " + max);

//        int idx1 = 1, idx2 = 3;
//        System.out.println(list);
//        swap(list, idx1, idx2);
//        System.out.println(list);
//        System.out.println(list);
//        Collections.sort(list); //ascending
//        System.out.println(list);
//
//        Collections.sort(list, Collections.reverseOrder()); //descending
//        System.out.println(list);


//        ArrayList<ArrayList<Integer>> mainList  = new ArrayList<>();
//        ArrayList<Integer> list = new ArrayList<>();
//        ArrayList<Integer> list2 = new ArrayList<>();
//        ArrayList<Integer> list3 = new ArrayList<>();
//
//        for(int i=1; i<=5; i++){
//            list.add(i*1);
//            list2.add(i*2);
//            list3.add(i*3);
//        }
//
//        mainList.add(list);
//        mainList.add(list2);
//        mainList.add(list3);
//
//        System.out.println(mainList);
//
//        for(int i=0; i< mainList.size(); i++){
//            ArrayList<Integer> currList = mainList.get(i);
//            for(int j=0; j<currList.size(); j++){
//                System.out.print(currList.get(j)+ " ");
//            }
//            System.out.println();//next line
//        }

        //Container with Most Water
//        ArrayList<Integer> height = new ArrayList<>();
//        height.add(1);
//        height.add(8);
//        height.add(6);
//        height.add(2);
//        height.add(5);
//        height.add(4);
//        height.add(8);
//        height.add(3);
//        height.add(7);
//
//        System.out.println(storeWater(height));

//        ArrayList<Integer> list = new ArrayList<>();
//        for(int i=1; i<=6; i++){
//            list.add(i);
//        }
//        int target = 50;
//        System.out.println(pairSum(list, target));

//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(11);
//        list.add(15);
//        list.add(6);
//        list.add(8);
//        list.add(9);
//        list.add(10);
//        int target = 106;
//        System.out.println(pairSum2(list, target));

        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(6);
        nums.add(5);
        nums.add(4);
        nums.add(9);

        System.out.println(monotone(nums));



    }
}
