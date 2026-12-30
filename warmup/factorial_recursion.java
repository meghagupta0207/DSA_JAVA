import java.util.*;

public class factorial_recursion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System .out.println("Enter a number to calculate the factorial using recursion");
        int num = sc.nextInt();
        if(num < 0){
            System.out.println("The number is not valid");
            sc.close();
            return;
        }
        int fact = factorial(num);
        System.out.println("The factorial of the number is: " + fact);
        sc.close();
    }

    public static int factorial(int n){
        if(n==0 || n==1){
            return 1;

        }
        else{
            return n * factorial(n-1);
        }
    }
    
}
