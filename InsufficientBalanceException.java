package com.codegnan.CustomException;


import java.util.Scanner;

//Custom Exception
class InsufficientBalanceException extends Exception {
 public InsufficientBalanceException(String message) {
     super(message);
 }
}