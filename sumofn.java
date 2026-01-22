
import java.util.Scanner;
public class sumofn {
    public static int numbers(int n){
       if(n==0)
        return 0;
       return n + numbers(n-1);
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(numbers(n));
        sc.close();
    }
}
