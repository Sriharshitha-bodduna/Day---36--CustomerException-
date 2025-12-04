package com.codegnan.CustomException;

import java.util.Scanner;

//Custom Exception
class InvalidEmailException extends Exception {
 public InvalidEmailException(String message) {
     super(message);
 }
}