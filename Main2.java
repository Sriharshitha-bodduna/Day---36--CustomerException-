package com.codegnan.CustomException;

import java.util.*;
public class Main2 {

    public static String setScore(int score) throws InvalidScoreException {
        if (score < 0 || score > 100) {
            throw new InvalidScoreException("InvalidScoreException");
        }
        return "Score set";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        try {
            System.out.println(setScore(score));
        } catch (InvalidScoreException e) {
            System.out.println("InvalidScoreException");
        }
    }
}