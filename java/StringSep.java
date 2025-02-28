import java.io.*;
import java.util.*;

class StringSep{
	public static void main(String args[]){
		 String poly = "26x^7+5x^6-8x^3+1x^1-2x^0";

        
        String[] numbers = poly.replace("^", "").split("((?=\\+)|(?=\\-)|x)");
	

        List<Integer> coeff = new ArrayList<>();
        List<Integer> expo = new ArrayList<>();

       
        for (int i = 0; i < numbers.length; i += 2) {
            coeff.add(Integer.parseInt(numbers[i]));
            expo.add(Integer.parseInt(numbers[i + 1]));
        }
		System.out.println(coeff);
		System.out.println(expo);
	}
}
