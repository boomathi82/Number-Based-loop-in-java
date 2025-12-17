import java.util.Scanner;
class Main1{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if (a<b)
            System.out.println(a +" is the smallest");
        else
            System.out.println(b +" is the smallest");
    }
}
