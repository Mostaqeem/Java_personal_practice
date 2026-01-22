package com.exception_handling.try_catch_resource;

import java.util.Scanner;

//import static java.lang.System.in;

public class Exception_Demo {
    public static void main(String[] args) {
        int[] myNumbers = {1, 2, 3};
        try(Scanner sc = new Scanner(System.in)){
            System.out.println(myNumbers[10]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Index 10 is out of bounds for array with length "+ myNumbers.length);
        }

    }
}
