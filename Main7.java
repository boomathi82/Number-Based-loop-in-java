import java.util.Scanner;
class Main7{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int lcm;
         int max =(a>b)?a:b;
         while (true){
            if (max%a==0 && max%b==0){
                lcm=max;
                break;
            }
            max++;
        }
        System.out.println(lcm);
    }
}

