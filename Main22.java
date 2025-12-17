import java.util.Scanner;
public class Main22{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();   
        int M=sc.nextInt();   
        int result=1;
         for (int i=1;i<=M;i++) {
            result*=N;
        }
        System.out.println(result);
    }
}
