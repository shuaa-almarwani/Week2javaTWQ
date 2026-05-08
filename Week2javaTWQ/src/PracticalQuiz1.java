//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);

//1. Write a Java program that accept three numbers from the user and print
//the largest number .
    System.out.println("---------Q1------------");
    System.out.println("enter first Number");
    int num1 = scanner.nextInt();
    System.out.println("enter second Number");
    int num2 = scanner.nextInt();
    System.out.println("enter third Number");
    int num3 = scanner.nextInt();
    scanner.nextLine();

    int largestNum = 0;
    if (largestNum < num1) {
        largestNum = num1;
    }
    if (largestNum < num2) {
        largestNum = num2;

    }
    if (largestNum < num3) {
        largestNum = num3;

    }

    System.out.println("The largest number is " + largestNum);

//    2. Write a Java program that accept a String and a number from the user,
//    then print the character at the given index( the number) .
    System.out.println("---------Q2------------");
    System.out.println("Enter a string");
    String stringInput = scanner.nextLine();
    System.out.println("Enter a number");
    int number = scanner.nextInt();
    for (int i = 0; i < stringInput.length(); i++) {
        if (number > stringInput.length()) {
            System.out.println(number+" is out of index ");
            break;
        } else if (stringInput.charAt(i) == stringInput.charAt(number)) {
            System.out.println("character at the given index  " + number + " is " + stringInput.charAt(i));
            break;
        }

    }

    //3.Write a Java program that allows the user to enter numbers repeatedly
    //until they choose to stop, then displays the total sum of all entered
    //numbers.
    System.out.println("---------Q3------------");
    int sum = 0;
    boolean running = true;
    while (running) {
        System.out.println("Please Enter -1- to start and (Enter NUMBER) Or -2- to end the program");
        int userInput = scanner.nextInt();
        switch (userInput) {
            case 1:
                System.out.println("enter a number");
                int numInput = scanner.nextInt();
                sum += numInput;

                break;
            case 2:
                System.out.println("the program Ending");
                running = false;
                break;
            default:
                System.out.println("enter only 1 or 2");
        }

    }
    System.out.println("total sum of all entered numbers = " + sum);


//4. Write a Java program to determine whether each number in a given
//array is positive or negative.
    System.out.println("---------Q4------------");
    int[] arr = {10, -21, 30, 31, -25};
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] > 0) {
            System.out.println(arr[i] + " is a positive number");
        } else if (arr[i] < 0) {
            System.out.println(arr[i] + " is a negative number");
        } else {
            System.out.println(arr[i] + " is Zero");

        }
    }

    // 5. Write a Java program to find the shortest word in a given array of strings
    System.out.println("---------Q5------------");
    String[] arrOfString = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};
    String shortestWord = arrOfString[0];
    for (int i = 0; i < arrOfString.length; i++) {
        if (arrOfString[i].length() < shortestWord.length()) {
            shortestWord = arrOfString[i];
        }

    }
    System.out.println(shortestWord);
}


//
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        q1(scanner);
//        q2(scanner);
//        q3(scanner);
//        q4();
//        q5();
//    }
//
//    // 1. largest number
//    static void q1(Scanner scanner) {
//        System.out.println("Q1");
//
//        int num1 = scanner.nextInt();
//        int num2 = scanner.nextInt();
//        int num3 = scanner.nextInt();
//
//        int largest = Math.max(num1, Math.max(num2, num3));
//
//        System.out.println("Largest: " + largest);
//    }
//
//    // 2. character at index
//    static void q2(Scanner scanner) {
//        System.out.println("Q2");
//
//        scanner.nextLine(); // تنظيف buffer
//        String text = scanner.nextLine();
//        int index = scanner.nextInt();
//
//        if (index >= 0 && index < text.length()) {
//            System.out.println(text.charAt(index));
//        } else {
//            System.out.println("Index out of range");
//        }
//    }
//
//    // 3. sum until stop
//    static void q3(Scanner scanner) {
//        System.out.println("Q3");
//
//        int sum = 0;
//
//        while (true) {
//            System.out.println("Enter 1 to add number, 2 to stop");
//            int choice = scanner.nextInt();
//
//            if (choice == 1) {
//                System.out.println("Enter number:");
//                sum += scanner.nextInt();
//            } else if (choice == 2) {
//                break;
//            } else {
//                System.out.println("Invalid input");
//            }
//        }
//
//        System.out.println("Sum = " + sum);
//    }
//
//    // 4. positive / negative
//    static void q4() {
//        System.out.println("Q4");
//
//        int[] arr = {10, -21, 30, 31, -25};
//
//        for (int num : arr) {
//            System.out.println(
//                    num + (num > 0 ? " positive" : num < 0 ? " negative" : " zero")
//            );
//        }
//    }
//
//    // 5. shortest word
//    static void q5() {
//        System.out.println("Q5");
//
//        String[] words = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};
//
//        String shortest = words[0];
//
//        for (String w : words) {
//            if (w.length() < shortest.length()) {
//                shortest = w;
//            }
//        }
//
//        System.out.println(shortest);
//    }
//}
//
//
//
