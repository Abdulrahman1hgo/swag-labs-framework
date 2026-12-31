package utils;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class PriceReader {

    public static double read (String text){
        String number = text.substring(text.indexOf("$")+1);
        return Double.parseDouble(number);
    }

    public static double round2 (double value){
        return Math.round(value * 100) / 100.0;
    }
    }
