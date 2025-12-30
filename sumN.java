import java.util.Scanner;
class sumN{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n ");
        int N= sc.nextInt();
        int sumn=N*(N+1)/2;
        System.out.println("sum:"+sumn);
        sc.close();
    }
}