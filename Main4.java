package com.codegnan.CustomException;

import java.util.*;

public class Main4 {

    public static String checkEmail(String email) throws InvalidEmailException {
        if (email == null || !email.contains("@")) {
            throw new InvalidEmailException("InvalidEmailException");
        }
        return "Valid email";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();

        // Convert literal "null" to actual null
        if (email.equals("null")) {
            email = null;
        }

        try {
            System.out.println(checkEmail(email));
        } catch (InvalidEmailException e) {
            System.out.println("InvalidEmailException");
        }
    }
}