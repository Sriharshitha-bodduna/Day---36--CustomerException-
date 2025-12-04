package com.codegnan.CustomException;

import java.util.*;

public class Main6 {

    public static String checkUsername(String username) throws InvalidUsernameException {
        if (username == null || username.length() < 5) {
            throw new InvalidUsernameException("InvalidUsernameException");
        }
        return "Valid username";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username = sc.nextLine();

        // Convert literal "null" to actual null
        if (username.equals("null")) {
            username = null;
        }

        try {
            System.out.println(checkUsername(username));
        } catch (InvalidUsernameException e) {
            System.out.println("InvalidUsernameException");
        }
    }
}