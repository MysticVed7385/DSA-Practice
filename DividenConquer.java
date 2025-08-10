public class DividenConquer {
    public static void printArr(int arr[]){
        for(int i=0; i< arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println(); //next line
    }

    public static void mergeSort(int arr[], int si, int ei){
        //base case
        if(si >= ei){
            return;
        }
        //kaam
        int mid = si + (ei-si)/2;
        mergeSort(arr, si, mid); //left part
        mergeSort(arr, mid+1, ei); //right part
        merge(arr, si, mid, ei);
    }

    public static void merge(int arr[], int si, int mid, int ei){
        int temp[] = new int[ei-si+1];
        int i = si; //iterator for left part
        int j = mid+1; //iterator for right part
        int k = 0; //iterator for temp[] arr

        while(i <= mid && j <= ei){
            //compairing
            if(arr[i] < arr[j]){
                temp[k++] = arr[i++];
            } else{
                temp[k++] = arr[j++];
            }
        }

        //agar mera left part bacha hua hai
        while(i<= mid){
            temp[k++] = arr[i++];
        }

        //agar mera right part bacha hua hai
        while(j <= ei){
            temp[k++] = arr[j++];
        }

        //copy values from temp[] to original arr[]
        for(i=si, k=0; k< temp.length; k++,i++){
            arr[i] = temp[k];
        }
    }

    public static void quickSort(int arr[], int si, int ei){
        //base case
        if(si >= ei){
            return;
        }
        //last element
        int pIdx = partition(arr, si, ei);
        quickSort(arr, si, pIdx-1); //left part
        quickSort(arr, pIdx+1, ei); //right part
    }

    public static int partition(int arr[], int si, int ei){
        int pivot = arr[ei];
        int i = si-1; //to make place for elements smaller than pivot

        for(int j=si ; j<ei; j++){
            if(arr[j] <= pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        //swap
        int temp = pivot;
        arr[ei] = arr[i]; //pivot = arr[i]
        arr[i] = temp;

        return i;
    }

    public static int search(int arr[], int tar, int si, int ei){
        //base case
        if(si > ei){
            return -1; //key not found
        }
        //kaam
        int mid = si + (ei-si)/2;

        //case found
        if(arr[mid] == tar){
            return mid;
        }

        //mid on L1
        if(arr[si] <= arr[mid]){
            //case a: L1 left
            if(arr[si] <= tar && tar <= arr[mid]){
                return search(arr, tar, si, mid-1);
            }
            //case b: mid right
            else{
                return search(arr, tar, mid+1, ei);
            }
        }

        //mid on L2
        else{
            //case c: L2 right
            if(arr[mid] <= tar && tar <= arr[ei]){
                return search(arr, tar, mid+1, ei);
            }
            //case d:  mid left
            else{
                return search(arr, tar, si,mid-1);
            }
        }
    }


    public static void main(String[] args) {
//        int arr[] = {6, 3, 9, 8, 2, 5,-5};
//        mergeSort(arr, 0, arr.length-1);
//        printArr(arr);
//        quickSort(arr, 0, arr.length-1);
//        printArr(arr);

//        int arr[] = {4, 5, 6, 7, 0, 1, 2};
//        int target = 6;
//        int tarIdx = search(arr, target, 0, arr.length-1);
//        System.out.println(tarIdx);

    }
}
