package com.codegnan.CustomException;


import java.util.Scanner;

//Unchecked Custom Exception
class InvalidInputException extends RuntimeException {
 public InvalidInputException(String message) {
     super(message);
 }
}