package core_java.exceptions.customised_exceptions;

import java.util.Scanner;

public class CustomizedException {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();

        if(age<18)
        {
            throw new TooYoungException("You are too young for the Voting");
        }
        else
        {
            System.out.println("You are eligible for Voting");
        }
    }
}
