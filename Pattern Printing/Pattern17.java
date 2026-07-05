import java.util.Scanner;
public class Pattern17 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int n =sc.nextInt();
        for(int i=1;i<=n;i++){
            char k='A';
            for(int t=1;t<=n-i;t++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print(k++ +" ");
            }
            k--;
            for(int m=1;m<=i-1;m++){
                System.out.print(--k +" ");
            }
            System.out.println("");
        }
        sc.close();
    }
}
