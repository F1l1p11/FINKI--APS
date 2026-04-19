import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.Scanner;

public class fifth {

    public static int evaluateExpression(String expression) {
        int [] array = new int [expression.length()];
        for (int i = 0; i < expression.length(); i++) {
            array[i] = 0;
        }
        int counter = 0;
        for  (int i = 0; i < expression.length(); i++) {
            if (Character.isDigit(expression.charAt(i))) {
                array[counter] = array[counter] * 10 + ((int)expression.charAt(i) - '0');
            } else {
                counter++;
            }
        }
        int [] tempResult = new int [counter + 1];
        int resCounter = 0;
        for (int i = 0; i < counter + 1; i++) {
            tempResult[i] = 1;
        }
        counter = 0;
        tempResult[counter] = array[counter];
        for (int i = 0; i < expression.length(); i++) {
            if (expression.charAt(i) == '+') {
                counter++;
                resCounter++;
                tempResult[resCounter] = array[counter];
            }
            if (expression.charAt(i) == '*') {
                tempResult[resCounter] *= array[counter+1];
                counter++;
            }
        }
        int finalResult = 0;
        for (int i = 0; i < resCounter + 1; i++) {
            finalResult += tempResult[i];
        }
        return finalResult;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader input=new BufferedReader(new InputStreamReader(System.in));
        System.out.println(evaluateExpression(input.readLine()));
    }
}
