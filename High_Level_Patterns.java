public class High_Level_Patterns {
    public static void hollowRectangle(int n, int m){
        //outer loop - no. of lines
        for(int i=1; i<=n; i++){
            //inner loop - to print hollow rectangle pattern
            for(int j=1; j<=m; j++){
                //boundary condition - cell (i,j)
                if(i == 1 || i == n || j == 1 || j == m) {
                    System.out.print("*");
                } else{
                    System.out.print(" ");
                }
            }
            System.out.println();//next line
        }
    }

    public static void invertedRotatedHalfPyramid(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop
            //spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println(); //next line
        }
    }

    public static void invertedHalfPyramidWithNumbers(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop
            for(int j=1; j<=(n-i+1); j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void floydsTriangle(int n){
        int counter = 1;
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop
            for(int j=1; j<=i; j++){
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }

    public static void zeroOneTriangle(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop
            for(int j=1; j<=i; j++){
                //what to print - 0 or 1
                if((i+j) % 2 == 0){
                    System.out.print("1");
                } else{
                    System.out.print("0");
                }
            }
            System.out.println(); //next line;
        }
    }

    public static void butterflyPattern(int n){
        //outer loop - first half
        for(int i=1; i<=n; i++){
            //inner loop - stars + spaces + stars
            //stars - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //spaces - 2*(n-i)
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //stars - i
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //outer loop - 2nd half
        for(int i=n; i>=1; i--){
            //inner loop
            //stars + spaces + stars
            //stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //spaces
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void solidRhombus(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop - spaces + stars
            //spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }

            //stars
            for(int j=1; j<=n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void hollowRhombus(int n){
        //outer loop
        for(int i=1; i<=n; i++){
            //inner loop - spaces + hollow rectangle
            //spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }

            //hollow Rectangle code
            for(int j=1; j<=n; j++){
                //boundary condition
                if(i == 1 || i == n || j == 1 || j == n){
                    System.out.print("*");
                } else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void diamondPattern(int n){
        //1st half - outer loop
        for(int i=1; i<=n; i++){
            //inner loop - spaces + stars
            //spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }

            //stars - 2*i-1
            for(int j=1; j<=(2*i-1); j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //2nd half - outer loop
        for(int i=n; i>=1; i--){
            //inner loop - spaces + stars
            //spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }

            //stars - 2*i-1
            for(int j=1; j<=(2*i)-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
//        hollowRectangle(10, 8);
//        invertedRotatedHalfPyramid(6);
//        invertedHalfPyramidWithNumbers(7);
//        floydsTriangle(7);
//        zeroOneTriangle(6);
//        butterflyPattern(5 );
//        solidRhombus(7);
//        hollowRhombus(8);
        diamondPattern(7);
    }
}
