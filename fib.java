
    import java.util.Scanner;
    public class fib {
    public static int  fi(int n){
        if(n==0||n==1)
            return n;
        return fi(n-1)+fi(n-2);
    }
        public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print(fi(i) + " ");
            sc.close();
        }
        
    }
}

