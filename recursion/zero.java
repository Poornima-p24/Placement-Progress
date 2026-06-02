package recursion;

public class zero {
     static int count(int n)
    {
        if(n==0)
        {
            return 0;
        }
        int digit=n%10;
        if(digit==0)
        {
        return 1+count(n/10);
        }
        return count(n/10);
    }
    public static void main(String args[])
    {
        int n=50000;
        System.out.println(count(n));
    }
}
