import java.util.*;
public class Division {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first num1");
        int a=sc.nextInt();
        System.out.println("enter second num");
        int b=sc.nextInt();
        if(b!=0){
            int res=a/b;
            System.out.println("Div="+res);
        }
        else{
            System.out.println("cannot divide by zero fljbljfnlsgn");
        }

    }
}
