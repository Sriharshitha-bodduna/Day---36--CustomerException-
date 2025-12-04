package com.codegnan.CustomException;

import java.util.Scanner;

//Custom Exception
class InvalidUsernameException extends Exception {
 public InvalidUsernameException(String message) {
     super(message);
 }
}