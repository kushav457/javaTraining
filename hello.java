import java.util.Scanner;
class hello{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Hello Java");
        System.out.println("Enter First Number");
        int a =sc.nextInt();
        System.out.println("Enter 2nd number");
        int b =sc.nextInt();
        
        int sum = a+b;
        int sub= a-b;
        int mul = a*b;
        int div = a/b;
        int rem = a%b;
        System.out.println("sum: "+sum+" sub:"+sub+" mul:"+mul+" div:"+div+" rem:"+rem);
    }
}