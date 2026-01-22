import java.util.Scanner;

public class reverse {
    public static void revnumbers(int n){
       if(n==0)
        return ;
        System.out.print(n%10);
        revnumbers(n/10);
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        revnumbers(n);
        sc.close();
    }
}
