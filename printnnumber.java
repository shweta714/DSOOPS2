import java.util.Scanner;
public class printnnumber {
        public static void printnumbers(int n){
          if(n==0)
            return ;
         printnumbers(n-1);
         System.out.print(n+" ");
    }
    public static void main (String[] args){
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        printnumbers(n);
        sc.close();
    }
}
