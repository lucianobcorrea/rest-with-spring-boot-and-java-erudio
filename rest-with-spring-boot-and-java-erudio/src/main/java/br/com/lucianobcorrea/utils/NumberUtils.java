package br.com.lucianobcorrea.utils;

import br.com.lucianobcorrea.exception.UnsupportMathOperationException;

public class NumberUtils {
    public static Double convertToDouble(String strNum) throws UnsupportMathOperationException {
        if(strNum == null || strNum.isEmpty()) {
            throw new UnsupportMathOperationException("Only numeric values!");
        }
        String number = strNum.replace(",", ".");
        return Double.parseDouble(number);
    }

    public static boolean isNumeric(String strNum) {
        if(strNum == null || strNum.isEmpty()) {
            return false;
        }
        String number = strNum.replace(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
