import java.util.Scanner;
public class Pattern15 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            char k='A';
            for(int j=i;j<=n;j++){
                System.out.print(k++ +" ");
            }
            System.out.println("");
        }
        sc.close();
    }
}
