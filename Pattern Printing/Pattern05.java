import java.util.Scanner;
public class Pattern05 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the numbers");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
        sc.close();
    }
}
