import java.util.*;
public class palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is a palindrome or not: ");
        int num = sc.nextInt();
        if(num < 0){
            System.out.println("The number is not valid");
            sc.close();
            return;
        }

    int rev = 0;
    int x = num;
    while(x!=0){
        int rem = x%10;
        rev = rev *10 +rem;
        x = x/10;
    }
    if(num == rev){
        System.out.println("The number is a palindrome.");
    }
    else{
        System.out.println("The number is not a palindrome.");
    }
    sc.close();
}
}
