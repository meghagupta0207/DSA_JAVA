import java.util.*;

public class armstrong_number {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is an Armstrong number or not: ");
        int num = sc.nextInt();
        if(num < 0){
            System.out.println("The number is not valid");
            sc.close();
            return;
        }
        int originalnum = num;
        int digits = String.valueOf(num).length();
        int sum = 0;
        while(num!=0){
            int rem = num%10;
            sum += Math.pow(rem, digits);
            num = num/10;
        }
        if(originalnum==sum){

            System.out.println("The number is an Armstrong number.");
        }
        else{
            System.out.println("The number is not an Armstrong number.");
        }

            
        }
    }
    

