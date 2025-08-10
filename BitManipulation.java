public class BitManipulation {
    public static void oddOrEven(int n){
        int bitmask = 1;
        if(((n & bitmask) == 0)){  //LSB = 0
            System.out.println("No is Even");
        } else{  // LSB = 1
            System.out.println("No. is odd");
        }
    }

    public static int getIthBit(int n, int i){
        int bitmask = 1 << i;
        if((n & bitmask) == 0){ //zero number
            return 0;
        } else{  //non-zero number
            return 1;
        }
    }

    public static int setIthBit(int n, int i){
        int bitmask = 1 << i;
        return n | bitmask; //as we are returning original number only setting ith bit
    }

    public static int clearIthBit(int n, int i){
        int bitmask = ~(1<<i);
        return n & bitmask; // as we are returning original number only clearing ith bit
    }

    public static int updateIthBit(int n, int i, int newBit){
//        if(newBit == 0){
//            return clearIthBit(n,i);
//        } else{
//            return setIthBit(n, i);
//        }

        n = clearIthBit(n,i);
        int bitmask = newBit << i;
        return n | bitmask;
    }

    public static int clearIBits(int n, int i){
        int bitmask = (~0) << i;
        return n & bitmask;
    }

    public static int clearBitsInRange(int n, int i, int j){
        int a = ((~0)<<(j+1));
        int b = (1<<i)-1;
        int bitmask = a|b;
        return n & bitmask;
    }

    public static boolean isPowerOf2(int n){
        return (n & (n-1)) == 0;
    }

    public static int countSetBits(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){ // check our LSB
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    public static int fastExpo(int a, int n){
        int ans = 1;

        while(n > 0){
            if((n & 1) != 0){ //checking LSB
                ans = ans * a;
            }

            a = a * a;
            n = n>>1;
        }
        return ans;
    }

    public static int modExpo(int a, int n, int x){
        int ans = 1;
        int constant = 1;
        while(n>0){
            if((n & 1) != 0){ //Checking LSB
                ans = ans*a;
                constant = ans % x;
            }

            a = a*a;
            n = n>>1;
        }
        return constant;
    }


    public static void main(String[] args) {
//        System.out.println(5 & 6);
//        System.out.println(5 | 6);
//        System.out.println(5 ^ 6);
//        System.out.println(~0);
//        System.out.println(~1);
//        System.out.println(8<<3);
//        System.out.println(6>>1);
//        oddOrEven(11);

//        System.out.println(getIthBit(21, 3));
//
//        System.out.println(setIthBit(10,1));
//
//        System.out.println(clearIthBit(10, 1));
//
//        System.out.println(updateIthBit(10,2,1));
//
//        System.out.println(clearIBits(15, 3));
//
//        System.out.println(clearBitsInRange(10,2,4));

//        System.out.println(isPowerOf2(32));

//        System.out.println(countSetBits(13));
//
//        System.out.println(fastExpo(5,4));

//        System.out.println(modExpo(5,117,19));

        int x = 3, y = 4;
        System.out.println("Before Swapping: x = " + x + " and y = " +y );
        x = x^y;
        y = x^y;
        x = x^y;
        System.out.println("After Swapping: x = " + x + " and y = " +y );
    }
}
