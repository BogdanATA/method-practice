package com.pluralsight;

import java.util.Scanner;

public class Format {
    public static void main(String[] args) {
        String result = formatName("Bob", "Smith");
        System.out.println(result);
    }
    public static String formatName(String first,String last){
       return (last + ", " + first);
    }
}
