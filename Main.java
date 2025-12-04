package com.codegnan.CustomException;

import java.util.Scanner;

public class Main {

	 public static String checkPositive(int num) throws NegativeNumberException {
	     if (num < 0) {
	         throw new NegativeNumberException("NegativeNumberException");
	     }
	     return "Positive";
	 }

	 public static void main(String[] args) {
	     Scanner sc = new Scanner(System.in);
	     int num = sc.nextInt();

	     try {
	         System.out.println(checkPositive(num));
	     } catch (NegativeNumberException e) {
	         System.out.println("NegativeNumberException");
	     }
	 }
	}
