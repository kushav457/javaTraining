import java.util.Scanner;
class DigitAnalyzer{
    int countDigit(int num ,int d){
        int count = 0;
        while(num!=0){
            if(num%10==d){
                count++;
            }
            num=num/10;
            
        }
        return count;
    }
    public static void main(String []args){
        DigitAnalyzer d= new DigitAnalyzer();
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the number");
        int number=sc.nextInt();
        System.out.println("Enter the frequency number which is too count");
        int a=sc.nextInt();

        

        System.out.println(d.countDigit(number,a));
    }
}