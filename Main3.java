package com.codegnan.CustomException;

import java.util.*;
public class Main3 {

    public static String validateInput(String input) {
        if (input == null || input.isEmpty()) {
            throw new InvalidInputException("InvalidInputException");
        }
        return "Valid";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        // Convert literal "null" to actual null
        if (input.equals("null")) {
            input = null;
        }

        try {
            System.out.println(validateInput(input));
        } catch (InvalidInputException e) {
            System.out.println("InvalidInputException");
        }
    }
} 