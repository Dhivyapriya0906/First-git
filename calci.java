import java.util.*;
public class calci{
    
    public static void main (String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter First number:");
        int n1=scan.nextInt();
        System.out.println("Enter Second number:");
        int n2=scan.nextInt();
        System.out.println("Enter the operation (+|-|*|%|/):");
        char op=scan.next().charAt(0);
        calculator(n1,n2,op);
    }
    public static void calculator(int num1,int num2,char op){
        System.out.print("The output is:");
        switch(op){
            case '+':
                System.out.println(num1+num2);
                break;
            case '-':
                if(num1>num2){
                    System.out.println(num1-num2);
                }
                else
                {
                    System.out.println(num2-num1);
                }
                break;
            case '*':
                System.out.println(num1*num2);
                break;
            case '%':
                 if(num1>num2){
                    System.out.println(num1%num2);
                }
                else
                {
                    System.out.println(num2%num1);
                }
                break;
            case '/':
                 if(num1>num2){
                    System.out.println(num1/num2);
                }
                else
                {
                    System.out.println(num2/num1);
                }
                break;
        }
    }
}