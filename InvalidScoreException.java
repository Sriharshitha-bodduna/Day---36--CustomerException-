package com.codegnan.CustomException;


import java.util.Scanner;

//Custom Exception
class InvalidScoreException extends Exception {
 public InvalidScoreException(String message) {
     super(message);
 }
}
