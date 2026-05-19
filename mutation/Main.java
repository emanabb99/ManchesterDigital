package mutation;

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    //Exercise - step addition
    public static int sumSequence(int begin, int end, int step) {
        if (end < begin) {
            throw new IllegalArgumentException("End integer smaller than beginning integer"); //you cant throw a general exception, you have to be more specific
        }
        int sum = 0;
        for (int i = begin; i <= end; i += step){
            sum += i;
        }
        return sum;
    }

    public static ArrayList<Integer> calculateCoins(int number) {
        if (number<0){
            throw new IllegalArgumentException("Number is less than zero");
        }
        int[] coins = {20,10,5,2,1};
        ArrayList<Integer> coinsArray = new ArrayList<>();
        for (int i: coins){
            while (number >= i){
                number -= i;
                coinsArray.add(i);
            }
        }
        return coinsArray;
    }

    public static String returnNumber(int number){
        if (number<0){
            throw new IllegalArgumentException("Number is less than zero");
        }
        return String.valueOf(number);
    }

    static void main() {
        int [] numbers = {1,2,3,4,5};
        int [] copiedNumbers = numbers;

        System.out.println("Copied numbers: ");
        for (int i: copiedNumbers){
            System.out.println(i); //a way to print out each number
        }

        System.out.println(Arrays.toString(copiedNumbers)); //nicely formatted copy of arrays

        //Mutation
        copiedNumbers[copiedNumbers.length-1] = 10;
        System.out.println("Numbers: " + Arrays.toString(numbers)); //the mutation has changed
        // both copiedNumbers and numbers because of line 8
        System.out.println("Copied numbers: " + Arrays.toString(copiedNumbers));

        //To overcome this
        copiedNumbers = Arrays.copyOf(numbers,numbers.length); //use this instead of line 8
        copiedNumbers = numbers.clone(); //or this can be used on more than just arrays


        //in the method, I threw a specific exception with a scenario
        //when I call the method, I catch the exception but it can be a general exception
        try {
            System.out.println(sumSequence(5,4,1));
        } catch (Exception e) {
            System.out.println(e.getMessage()); //you can catch a general expression
        }

        //Exercise 3 - coins
        try{
            System.out.println("Coins required for " + returnNumber(47) + "p: " + calculateCoins(47));
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //Exercise 4 - boomerang
        int [] numberList = {3,7,3,2,1,5,1,2,2,-2,2};
        int boomerangCount = 0;
        ArrayList<int[]> boomerangList = new ArrayList<>(); //another way of making it 2d without setting the size
        for (int i = 2; i < numberList.length; i++) {
            if (numberList[i] == numberList[i - 2] && numberList[i] != numberList[i - 1]) {
                boomerangCount++;
                    boomerangList.add(new int[] //add 3 numbers to the list
                            {numberList[i-2],
                            numberList[i-1],
                            numberList[i]
                    });
            }
        }
        System.out.println(boomerangCount + " total boomerangs: ");
        for (int[] row: boomerangList){
            System.out.println(Arrays.toString(row));
        }
    }
}
