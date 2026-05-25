import java.util.*;
public class Lucus
{
    public static void main()
    {
        int n1=2,n2=1,n3,i,t;
        Scanner sc=new Scanner(System,.in);
        System.out.println("enter no");
        t=sc.nextInt();
        for(i=1;i<=t;i++)
        {
            System.out.println(n1+"\t");
            n3=n1+n2;
            n1=n2;
            n2=n3;
        }
    }
}