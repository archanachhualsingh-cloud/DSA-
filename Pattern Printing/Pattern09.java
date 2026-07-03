import java.util.Scanner;
public class Pattern09 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int k=0;k<((2*i)+1);k++){
                System.out.print("*");
            }
            System.out.println("");
        }
        for(int i=0;i<n;i++){
              for(int l=0;l<i;l++){
                System.out.print(" ");
            }
            for(int m=0;m<(2*(n-i)-1);m++){
                System.out.print("*");
            }
            System.out.println("");
        }
        sc.close();
    }
}
