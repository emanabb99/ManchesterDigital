import java.util.Arrays;
import java.util.HashMap;

public class session3 {
    static void main() {
        int speed = 90;

        String message = (speed >= 120) //check if speed is over 120
                ? "Too fast" //if true
                : (speed >= 80) //nested if
                  ? "Fast" //if true
                  : "OK"; //else

        System.out.println(message);

        int steps = 2000;
        int caloriesBurnt = steps < 2000 ? 50 : 100; //this can look cleaner

        //is the same as

        int caloriesBurnt1 = 0;
        int steps1 = 2000;

        if (steps1 < 2000) {
            caloriesBurnt1 = 50;
        } else {
            caloriesBurnt1 = 100;
        }

        //Exercise - Activity 1

        int dayOfWeek = (int) (Math.random() * (8 - 1) + 1); //This example returns a random number between the specified values.
        // The returned value is no lower than (and may equal) min, and is less than (and not equal) max.
        if (dayOfWeek <= 7 && dayOfWeek >= 1) {
            if (dayOfWeek == 1) {
                System.out.println("Today is Monday");
            } else if (dayOfWeek == 2) {
                System.out.println("Today is Tuesday. Let's go to the gym.");
            } else if (dayOfWeek == 3) {
                System.out.println("Today is Wednesday");
            } else if (dayOfWeek == 4) {
                System.out.println("Today is Thursday. Let's go to the gym");
            } else if (dayOfWeek == 5) {
                System.out.println("Today is Friday");
            } else if (dayOfWeek == 6) {
                System.out.println("Today is Saturday");
            } else if (dayOfWeek == 7) {
                System.out.println("Today is Sunday. Let's do gardening");
            }
        } else {
            System.out.println("Invalid number entered.");
        }

        //Exercise - Activity 2

        String[] shotNames = {"Hole in one!", "Eagle", "Birdie", "Par", "Bogey", "Double bogey", "Quit"};
        int par = (int) ((Math.random() * 3) + 3);
        int strokes = (int) (Math.random() * 11);
        System.out.println("Par: " + par + "\n" + "Strokes: " + strokes);

        int difference = strokes - par;

        if (difference >= 3) {
            System.out.println(shotNames[6]);
        } else if (difference == 2) {
            System.out.println(shotNames[5]);
        } else if (difference == 1) {
            System.out.println(shotNames[4]);
        } else if (difference == 0) {
            System.out.println(shotNames[3]);
        } else if (difference == -1) {
            System.out.println(shotNames[2]);
        } else if (difference == -2) {
            System.out.println(par == 3 ? shotNames[0] : shotNames[1]); //using ternary syntax avoids nested if
        } else if (strokes == 1) {
            System.out.println(shotNames[0]);
        } else {
            System.out.println("Take a shot");
        }

        //Exercise - Activity 4
        double totalSalary = 0;
        for (int i = 1; i <= 500; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                totalSalary += i;
                System.out.println(i);
            }
        }
        System.out.println(totalSalary);

        //Exercise - Activity 5
        String text = "hello";
        int times = 3;
        for (int i = 1; i <= times; i++) {
            System.out.print(text);
        }
        System.out.println();

        System.out.println(text.repeat(times)); //this also works

        //Exercise - Activity 6

        HashMap<Integer, Integer> timings = new HashMap<>();
        for (int i = 0; i < 5; i++) {
            timings.put(i, 300);
        }
        for (int i = 5; i < 10; i++) {
            timings.put(i, 350);
        }
        for (int i = 10; i < 15; i++) {
            timings.put(i, 500);
        }
        for (int i = 15; i < 20; i++) {
            timings.put(i, 700);
        }
        for (int i = 20; i < 24; i++) {
            timings.put(i, 400);
        }

        int entryHour = 2;
        int exitHour = 6;
        int totalPricePence = 0;

//        for (int i = entryHour; i < exitHour; i++){
//            int pricePerHour = 0;
//            if (0 <= i && i < 5 ) {
//                pricePerHour = 300;
//                totalPricePence += pricePerHour;
//            }
//            else if (5 <= i && i < 10) {
//                pricePerHour = 350;
//                totalPricePence += pricePerHour;
//            }
//            else if (10 <= i && i < 15) {
//                pricePerHour = 500;
//                totalPricePence += pricePerHour;
//            }
//            else if (15 <= i && i < 20) {
//                pricePerHour = 700;
//                totalPricePence += pricePerHour;
//            }
//            else if (20 <= i && i < 24) {
//                pricePerHour = 400;
//                totalPricePence += pricePerHour;
//            }
//        }

        for (int i = entryHour; i < exitHour; i++) {
            totalPricePence += timings.get(i);
        }
        //this gives the same result :D

        int totalPricePound = totalPricePence / 100;
        System.out.println("Your total charge is: £" + totalPricePound);

        //Exercise - Fibonacci
        int[] numberList = new int[10];
        numberList[0] = 0;
        numberList[1] = 1;

        for (int i = 2; i < numberList.length; i++) {
            numberList[i] = numberList[i - 1] + numberList[i - 2];
        }
        System.out.println(Arrays.toString(numberList));

        //or you can use the following without having to initalize the first two numbers
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            if (i < 2) {
                numbers[i] = i;
            } else {
                numbers[i] = numbers[i - 1] + numbers[i - 2];
            }
        }
        System.out.println(Arrays.toString(numbers));
    }
}


