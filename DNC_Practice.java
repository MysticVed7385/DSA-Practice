public class DNC_Practice {
    //function for printing array
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    //function for mergeSort
    public static void mergeSort(String arr[], int si, int ei){
        //base case
        if(si >= ei){
            return;
        }

        int mid = si + (ei-si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);
        merge(arr, si, mid, ei);
    }

    public static void merge(String arr[], int si, int mid, int ei){
        String temp[] = new String[ei-si+1];
        int i = si; //iterator for left part
        int j = mid+1; //iterator for right part
        int k = 0; //iterator for temp array

        while(i <= mid && j <= ei){
            if(arr[i].compareTo(arr[j]) <= 0){
                temp[k++] = arr[i++];
            } else{
                 temp[k++] = arr[j++];
            }
        }

        //if my left part is not over
        while(i <= mid){
            temp[k++] = arr[i++];
        }

        //if my right part is not over
        while(j <= ei){
            temp[k++] = arr[j++];
        }

        //copying temp to original
        for(i=si, k=0; k<temp.length; i++,k++){
            arr[i] = temp[k];
        }

    }

//    public static int majorityElement(int nums[]){
//        int major = nums.length/2;
//
//        for(int i=0; i< nums.length; i++){
//            int count = 0;
//            for(int j=0; j<nums.length; j++){
//                if(nums[i] == nums[j]){
//                    count++;
//                }
//            }
//
//            if(count > major){
//                return nums[i];
//            }
//        }
//        return -1;
//    }

    public static int majorityElement(int nums[]){
        return majorityElementRec(nums, 0, nums.length-1);
    }

    public static int majorityElementRec(int nums[], int si, int ei){
        //base case
        if(si == ei){
            return nums[si];
        }

        int mid = si + (ei-si)/2;
        int left = majorityElementRec(nums, si, mid);
        int right = majorityElementRec(nums, mid+1, ei);

        if(left == right){
            return left;
        }

        int lC = count(nums, left, si, ei);
        int rC = count(nums, right, si, ei);

        return lC > rC ? left: right;
    }

    public static int count(int nums[], int num, int si, int ei){
        int count= 0;
        for(int i=si; i<ei; i++){
            if(nums[i] == num){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
//        String arr[] = {"sun", "earth", "mars", "mercury"};
//
//        mergeSort(arr, 0, arr.length-1);
//        printArr(arr);

        int nums[] = {2,2,1,1,1,2};
        System.out.println(majorityElement(nums));

    }
}
