// import java.util.*;
public class patterns {
    public static void main(String[] args) {
        // hollow_rect(4, 9);
        // invRotHalfPyramid(6);
        // invNumberHalfPyramid(8);
        // floydsTriangle(5);
        // zeroOneTraingle(5);
        // butterflyPattern(10);
        // hollowRhombus(5);
        // diamondPattern(8);
        // numPyramid(9);
        palindromicPyramid(8);
    }    
    public static void hollow_rect(int rows, int cols){
        for (int i = 1; i<= rows; i++){
            for (int j = 1; j<=cols; j++){
                if (i == 1|| j == 1|| i == rows|| j == cols){
                    System.out.print(" * ");
                }else{
                    System.out.print("   ");
                }

            }
            System.out.println();
        }
    }
    public static void invRotHalfPyramid(int n){
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<=n-i; j++){
                System.out.print("   ");
            }
            for (int j = 1; j<=i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    public static void invNumberHalfPyramid(int n){
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<= n-i+1;j++ ){
                System.out.print(j+" ");
            }
            System.out.println();
        }

    }
    public static void floydsTriangle(int n){
        int k = 1;
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<= i;j++ ){
                System.out.print(k+" ");
                k++;
            }
            System.out.println();
        }

    }
    public static void zeroOneTraingle(int n){
        for (int i = 1; i<= n; i++){
            for (int j = 1; j<= i; j++){
                if ((i+j)%2==0){
                    System.out.print(1+" ");
                }
                else{
                    System.out.print(0+" ");
                }
            }
            System.out.println();
        }
    }
    public static void butterflyPattern(int n){
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<= i; j++){
                System.out.print(" * ");
            }
            for (int j = 1; j<= 2*(n-i); j++){
                System.out.print("   ");
            }
            for (int j = 1; j<=i; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<= n-i+1; j++){
                System.out.print(" * ");
            }
            for (int j = 1; j<=2*(i-1); j++){
                System.out.print("   ");
            }
            for (int j = 1; j<=n-i+1; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    public static void solidRhombus(int n){
        for (int i = 1; i<= n; i++){
            for(int j = n-i; j>=1; j--){
                System.out.print("   ");
            }
            for (int j = 1; j<=n; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    public static void hollowRhombus(int n){
        for (int i = 1; i<= n; i++){
            for(int j = n-i; j>=1; j--){
                System.out.print("   ");
            }
            for (int j = 1; j<=n; j++){

                if (i == 1 || i == n || j == 1 || j== n){
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
    public static void diamondPattern(int n){
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<=n-i; j++){
                System.out.print("   ");
            }
            for(int j = 1; j<=2*i-1; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        for (int i = n; i>=1; i--){
            for (int j = 1; j<=n-i; j++){
                System.out.print("   ");
            }
            for(int j = 1; j<=2*i-1; j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
        
    }
    public static void numPyramid(int n){
        int k = 1;
        for (int i =1; i<=n; i++){
            for (int j = 1; j<=n-i; j++){
                System.out.print(" ");
            }
            for (int j=1; j<=i; j++){
                System.out.print(k+" ");

            }
            k++;
            System.out.println();
        }
    }
    public static void palindromicPyramid(int n){ 
        for (int j = 1; j<=n; j++){
            for (int i = 1; i<= n-j; i++){
                System.out.print("  ");
            }
            for (int i = 1; i<=j; i++){
                System.out.print(j-i+1+" ");
            }
            for (int i = 1; i<=j-1; i++){
                System.out.print(i+1+" ");
            }
            System.out.println();
        }
    }
}