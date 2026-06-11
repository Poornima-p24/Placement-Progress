import java.util.*;

public class repeat {
    public static void main(String args[])
    {
     Scanner scan=new Scanner(System.in);
     int n=scan.nextInt();
     int[] arr=new int[n];
     for(int i=0;i<n;i++)
     {
        arr[i]=scan.nextInt();
     }
     for(int i=0;i<n;i++)
     {
        System.out.print(" "+arr[i]);
     }
     int max=arr[0];
     for(int i=1;i<arr.length;i++)
     {
        if(arr[i]>max)
        {
            max=arr[i];
        }
     }
     int[] freq=new int[max+1];
     for(int i=0;i<arr.length;i++)
     {
        freq[arr[i]]++;
        if( freq[arr[i]]>1)
        {
            System.out.print(arr[i]);
        }
     }

    }
}
