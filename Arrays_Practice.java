public class Arrays_Practice {
    public static void maxSubarraySum(int numbers[]){
        int maxSum = Integer.MIN_VALUE;

        //start
        for(int i=0; i<numbers.length; i++){
            //end
            for(int j=i; j< numbers.length; j++){
                int currSum = 0;
                //start to end
                for(int k=i; k<=j; k++){
                    System.out.print(numbers[k] + " ");
                    currSum += numbers[k];
                    if(currSum > maxSum){
                        maxSum = currSum;
                    }

                }
                System.out.println();
                System.out.println("sum of subarrays: " + currSum);
            }

        }
        System.out.println("Max subarray sum is: " + maxSum);
    }

    public static void prefixSubarraySum(int numbers[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        int prefix[] = new int[numbers.length]; //prefix array created

        //put elements in prefix array
        prefix[0] = numbers[0];
        for(int i=1; i< prefix.length; i++){
            prefix[i] = prefix[i-1] + numbers[i];
        }

        for(int i=0; i< numbers.length; i++){
            int start = i;
            for(int j=i; j< numbers.length; j++){
                int end = j;
                currSum = start == 0? prefix[end] : prefix[end] - prefix[start-1];
                if(currSum > maxSum){
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Maximum subarray sum using prefix sum approach is: " + maxSum);
    }

    public static void kadanes_maxSubarraySum(int numbers[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;

        for(int i=0; i<numbers.length; i++){
            currSum += numbers[i];
            if(currSum < 0){
                currSum = 0;
            }
            maxSum = Math.max(currSum,maxSum);
        }
        System.out.println("Maximum subarray sum using kadane's algorithm is: " + maxSum);
    }

    public static int trappedRainwater(int height[]){
        int n = height.length;

        //calculate leftmax boundary array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for(int i=1; i<n; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }

        //calculate rightmax boundary array
        int rightMax[] = new int[n];
        rightMax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }

        //loop
        int trappedWater = 0;
        for(int i=0; i<n; i++){

            //waterLevel = min(leftmax, rightmax);
            int waterLevel = Math.min(leftMax[i], rightMax[i]);

            //trapped water = trappedWater + waterLevel - height[i];
            trappedWater += waterLevel - height[i];
        }
        return trappedWater;
    }

    public static int buyAndSellStocks(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i=0; i<prices.length; i++){
            //case-1-> SP > BP
            if(buyPrice < prices[i]){
                int profit = prices[i] - buyPrice; //today's profit

                maxProfit = Math.max(profit, maxProfit); //ab tak ka profit
            } else{
                buyPrice = prices[i];
            }
        }

        return maxProfit;
    }


    public static void main(String[] args) {
        //to find maximum subarray sum using 3 techniques:
        //1. brute force approach
//        int numbers[] = {1,-2,6,-1,3};
//        maxSubarraySum(numbers);
        //2. prefix sum approach
//        int numbers[] = {1,-2,6,-1,3};
//        prefixSubarraySum(numbers);
        //3. kadane's algorithm
//        int numbers[] = {-1,-2,-3,-4};
//        kadanes_maxSubarraySum(numbers);

        //Trapped Rainwater problem solution
//        int height[] = {4,2,0,6,3,2,5};
//        System.out.println("Trapped rainwater is: " + trappedRainwater(height));

        //Buy and Sell Stocks
//        int prices[] = {7,1,5,3,6,4};
//        System.out.println("Maximum Profit is: " + buyAndSellStocks(prices));

        //to find a distinct element in array or not
        int nums[] = {1,2,3,4};

    }
}
