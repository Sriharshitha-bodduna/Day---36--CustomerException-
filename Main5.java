package com.codegnan.CustomException;

import java.util.*;

public class Main5 {

    public static String withdraw(int balance, int amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("InsufficientBalanceException");
        }
        return "Withdrawn";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = sc.nextInt();
        int amount = sc.nextInt();

        try {
            System.out.println(withdraw(balance, amount));
        } catch (InsufficientBalanceException e) {
            System.out.println("InsufficientBalanceException");
        }
    }
}