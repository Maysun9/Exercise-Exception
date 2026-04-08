package org.example;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){//  Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//two numbers , takes two numbers as input
        Scanner input = new Scanner(System.in);
        try {
            System.out.println("please enter first number ");
            int num1 = input.nextInt();
            System.out.println("Please enter second number ");
            int num2 = input.nextInt();
            sum(num1, num2);
            sub(num1, num2);
            mult(num1, num2);
            divide(num1, num2);
            remainder(num1, num2);
            System.out.println("************************************************************************************************** ");
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("please enter a number");
        }
        // Q2= Write a Java program that takes a number as input and prints its multiplication table up to
        //10.
        System.out.println("please enter number to multiplication");
        try {
            int numb = input.nextInt();
            multiplication(numb);
        } catch (InputMismatchException e) {
            System.out.println("please enter a number");
        }
        System.out.println("************************************************************************************************** ");
        // Q3= Write a Java program to print the area and perimeter of a circle.   missing something
        System.out.println("please enter radius of circle");
        try {
            double radius = input.nextDouble();
            //double perimeter = 2 * Math.PI * radius;
            // double area = Math.PI * radius * radius;
            areaCircle(radius);
        } catch (InputMismatchException e) {
            System.out.println("please enter a number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
         /* method MATH.PT same number 3.14.
        i wrote (3.14*(radius *2)) and it gives me same number */
        System.out.println("************************************************************************************************** ");
// Q4=  Java program to find out the average of a set of integers
        System.out.println("please enter number to find average ");
        try {
            int avNum = input.nextInt();
            double sum = 0;
            for (int k = 1; k <= avNum; k++) {
                System.out.println("Please enter number:");
                int numm = input.nextInt();
                sum += numm;
            }
            double average = sum / avNum;
            System.out.println("The average is " + average);
        } catch (InputMismatchException e) {
            System.out.println("please enter valid number ");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("************************************************************************************************** ");
//Q5= Write a Java program that accepts three integers as input, adds the first two integers
//together, and then determines whether the sum is equal to the third integer.
        System.out.println("please enter first number");
        try {
            int numb1 = input.nextInt();
            System.out.println("please enter second number");
            int numb2 = input.nextInt();
            System.out.println("please enter third number");
            int numb3 = input.nextInt();
            if ((numb1 + numb2) == numb3) {
                System.out.println("The result is true");
            } else {
                System.out.println("please enter second number");
                System.out.println("The result is false");
            }
        } catch (InputMismatchException e) {
            System.out.println("Enter only numbers");
        }
        System.out.println("************************************************************************************************** ");
        // Q6= Write a Java program to reverse a word.
        try {
            System.out.println("please enter any word to reverse ");
            input.nextLine();
            String word = input.nextLine();
            String reword = reverseWord(word);
            char ch;
            for (int i = 0; i < word.length(); i++) {
                ch = word.charAt(i);
                reword = ch + reword;
            }
            System.out.println("Reverse word " + reword);
        } catch (InputMismatchException e) {
            System.out.println("Please enter a word");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("************************************************************************************************** ");

// Q7= Java program to check whether the given number is even or odd
        try {
            System.out.println("enter number to check if even or odd");
            int nuum = input.nextInt();
            if (nuum % 2 == 0) {
                System.out.println("The number is Even");
            } else {
                System.out.println("The number is Odd");
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number");
        }

        System.out.println("************************************************************************************************** ");
//Q8= Java program to convert the temperature in Centigrade to Fahrenheit
        System.out.println("please enter number to convert temperature in Centigrade to Fahrenheit");
        try {
            double temp = input.nextDouble();
            double tempf = (1.8 * temp) + 32;
            System.out.println("temperature in Centigrade " + temp);
            System.out.println("temperature in Fahrenheit " + tempf);
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number");
        }
        System.out.println("************************************************************************************************** ");

// Q9 Write a Java program that takes a string and a number from the user,then prints the
//character in the given index.
        input.nextLine();
        try {
            System.out.println("Please enter a word: ");
            String wordd = input.nextLine();

            System.out.println("Please enter a number u want to see the character ");
            int index = input.nextInt();
            System.out.println(wordd.charAt(index));
        } catch (InputMismatchException e) {
            System.out.println("Please enter number for the index.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("************************************************************************************************** ");
// Q10= Write a Java program to print the area and perimeter of a rectangle.
        try {
            System.out.println("Please enter the width");
            double width = input.nextDouble();
            System.out.println("Please enter the height");
            double height = input.nextDouble();
            crectangle(width, height);
        } catch (InputMismatchException e) {
            System.out.println("Enter a number");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("************************************************************************************************** ");
// Q11= Write a Java program to compare two numbers.
        try {
            System.out.println("Please enter the first number to compare ");
            int fnum = input.nextInt();
            System.out.println("Please enter the second number to compare ");
            int senum = input.nextInt();
            if (fnum != senum) {   // i used if for all cases cuz we need to print it all , if we need just one we use if else and else
                System.out.println(fnum + " != " + senum);
            }
            if (fnum < senum) {
                System.out.println(fnum + " < " + senum);
            }
            if (fnum <= senum) {
                System.out.println(fnum + " <= " + senum);
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number");
        }
        System.out.println("************************************************************************************************** ");
//  Q12= Write a Java program to convert seconds to hours, minutes and seconds
        try {
            System.out.println("Please enter the seconds to convert it to hours, minutes and seconds ");
            int second = input.nextInt();
            seconds(second);
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number for the seconds");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("************************************************************************************************** ");
// Q13= Write a Java program that accepts four integers from the user and prints equal if all
//four are equal, and not equal otherwise
        try {
            System.out.println("please enter  first number  to see if it equal or not");
            int fiNum = input.nextInt();
            System.out.println("please enter  second number  to see if it equal or not");
            int secNum = input.nextInt();
            System.out.println("please enter  third number  to see if it equal or not");
            int thiNum = input.nextInt();
            System.out.println("please enter  fourth number  to see if it equal or not");
            int forNum = input.nextInt();
            if (fiNum == secNum && secNum == thiNum && thiNum == forNum) {
                System.out.println("Numbers are equal (:");

            } else {
                System.out.println("Numbers are not equal!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number");
        }
        System.out.println("************************************************************************************************** ");
//Q14 Write a Java program that reads an integer and check whether it is negative, zero, or
//positive.
        System.out.println("please enter a number to check if it negative or positive");
        try {
            int intNum = input.nextInt();

            if (intNum > 0) {
                System.out.println("Number is positive");
            } else if (intNum < 0) {
                System.out.println("Number is negative");
            } else {
                System.out.println("The number you entered is zero");
            }
        } catch (InputMismatchException e) {
            System.out.println("Please enter a number");
        }
        System.out.println("************************************************************************************************** ");
//Q15= Write a program to enter the numbers till the user wants and at the end it
//should display the count of positive, negative and zeros entered (End loop use -1 ,
//Don’t count -1)
        int val = 1;
        int numPo = 0;
        int numNa = 0;
        int numZero = 0;
        while (true) {
            try {
                System.out.println("please enter a number");
                val = input.nextInt();

                if (val == -1) {
                    break;
                } else if (val < 0) {
                    numNa++;
                } else if (val > 0) {
                    numPo++;
                } else {
                    numZero++;
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number");
            }
        }
        System.out.println("positive number: " + numPo);
        System.out.println("zero: " + numZero);
        System.out.println("negative number: " + numNa);
        System.out.println("************************************************************************************************** ");
//Q16 - Write a program that prompts the user to input an integer and then outputs the
//number with the digits reversed.
        System.out.println("please enter a number ");
        try {
            int numberr = input.nextInt();
            int reversNum = 0;
            while (numberr != 0) {
                int last = numberr % 10;
                reversNum = reversNum * 10 + last;
                numberr = numberr / 10;
            }
            System.out.println("reversed digits is: " + reversNum);
        } catch (InputMismatchException e) {
            System.out.println("Please enter  a number");
        } catch (NoSuchElementException e) {
            System.out.println("Please enter a number");
        }
        System.out.println("************************************************************************************************** ");
//Q17 - Write a program to enter the numbers till the user wants and at the end the
//program should display the largest and smallest numbers entered.
        int numberUser;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        String decision = "";

        do {
            try {
                System.out.println("please enter a number: ");
                numberUser = input.nextInt();

                if (numberUser > max) {
                    max = numberUser;
                }
                if (numberUser < min) {
                    min = numberUser;
                }
                input.nextLine();
                System.out.println("Do you want to continue (yes / no)");
                decision = input.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number");
                input.nextLine();
            }
        } while (decision.equalsIgnoreCase("yes"));

        System.out.println("The largest number: " + max);
        System.out.println("The smallest number: " + min);
        System.out.println("************************************************************************************************** ");
//  q18= - Determine and print the number of times the character ‘a’ appears in the input
//entered by the user.
        try {
            System.out.println("Please enter a sentence: ");
            String sentence = input.nextLine();
            int count = 0;

            for (int o = 0; o < sentence.length(); o++) {
                if (sentence.charAt(o) == 'a' || sentence.charAt(o) == 'A') {
                    count++;
                }
            }
            System.out.println("Number of a's: " + count);
        } catch (InputMismatchException e) {
            System.out.println("Please enter a sentence");
        } finally {
            input.close();
        }
    }

        // for q 1
        public static void sum(int num1, int num2) {
            System.out.println("The sum " + num1 + " + " + num2 + " = " + (num1 + num2));
        }

        public static void sub(int num1, int num2) {
            System.out.println("The subtract " + num1 + " - " + num2 + " = " + (num1 - num2));
        }

        public static void mult(int num1, int num2) {
            System.out.println("The multiply " + num1 + " X " + num2 + " = " + (num1 * num2));

        }

        public static void divide(int num1, int num2) {
            System.out.println("The divide " + num1 + " / " + num2 + " = " + (num1 / num2));
        }

        public static void remainder(int num1, int num2) {
            System.out.println("The remainder " + num1 + " mod " + num2 + " = " + (num1 % num2));
        }

        // for q2
        public static void multiplication(int numb) {
            try {
                if (numb == 0) {
                    throw new Exception("please enter a number not 0 ");
                } else {
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(numb + "X" + i + "=" + (numb * i));
                    }
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        //for q3
        public static void areaCircle(double radius) throws Exception {
            System.out.println("Perimeter is = " + (2 * Math.PI * radius));
            System.out.println("Area is = " + (Math.PI * radius * radius));
        }

        //for q4
        public static double aver(int avNum, Scanner input) throws Exception {
            double sum = 0;
            for (int k = 1; k <= avNum; k++) {
                System.out.println("Please enter number:");
                int numm = input.nextInt();
                sum += numm;
            }
            return sum / avNum;
        }

        // for q6
        public static String reverseWord(String word) throws Exception {
            if (word.trim().isEmpty()) {
                throw new Exception("empty string! please write a word");
            }
            String reword = "";
            for (int ind = 0; ind < word.length(); ind++) {
                reword = word.charAt(ind) + reword;
            }
            return reword;
        }
        //q10
        public static void crectangle(double width, double height) throws Exception {
            if (width < 0 || height < 0) {
                throw new Exception("Width and height must be postive number");
            }

            double area = width * height;
            double perimeter = 2 * (width + height);

            System.out.println("The area of rectangle with " + width + " width" + " and " + height + " height " + " is: " + area);
            System.out.println("The perimeter of rectangle with " + width + " width" + " and " + height + " height " + " is: " + perimeter);
        }

        //12
        public static void seconds(int second) throws Exception {
            if (second < 0) {
                throw new Exception("Seconds can not be negative !!");
            }
            int sec = second % 60;
            int minute = second / 60;
            int hour = minute / 60;
            minute = minute % 60;
            System.out.println(hour + ":" + minute + ":" + sec);
        }
    }
