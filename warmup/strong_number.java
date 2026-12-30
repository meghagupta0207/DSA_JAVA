import java.util.*;

public class strong_number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to be checked for strong number or not");
        int num = sc.nextInt();
        int sum = 0;
        int original = num;
        while(num != 0){
            int rem = num%10;
            sum = sum + factorial(rem);
            num = num/10;

        }
        if(sum == original){
            System.out.println("The number is a strong number");
        }
        else{
            System.out.println("The number is not a strong number");
        }
    }

    public static int factorial(int n){
        int fact = 1;
        for(int i =1; i <= n ; i++){
            fact = fact * i;
        }
        return fact;
    }
    
}
