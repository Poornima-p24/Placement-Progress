import java.util.Scanner;
public class leap {
    public static void main(String args[])
    {
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        if(a%400==0 || (a%4==0 && a%100!=0))
        {
            System.out.println("leap year");
        }
        else{
             System.out.println("not leap year");
        }
    }
}
