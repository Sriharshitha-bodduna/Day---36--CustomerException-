package com.codegnan.CustomException;

import java.util.*;
public class Main1 {

    public static String setAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("InvalidAgeException");
        }
        return "Age set";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        try {
            System.out.println(setAge(age));
        } catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException");
        }
    }
}