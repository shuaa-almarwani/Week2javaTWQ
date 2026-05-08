//void main() {
//    Scanner scanner = new Scanner(System.in);
//    // Q1.Write a program to find all of the longest word in a given dictionary.
//    String[] words = {"cat", "dog", "red", "is", "am"};
//    ArrayList<String> longestWordsList = new ArrayList<>();
//    int longestWord = words[0].length();
//    for (String word : words) {
//        if (word.length() >= longestWord) {
//            longestWordsList.add(word);
//        }
//    }
//    System.out.println(longestWordsList);
//    System.out.println("-----------------------------------------------------------------");
//    //-----------------------------------------------------------------
//
//    //Q2. Write a program that displays the number of occurrences of an element in the array.
//    int[] numbers = {1, 1, 1, 3, 3, 5};
//    int countOf1 = 0;
//    int countOf3 = 0;
//    int countOf9 = 0;
//    for (int num : numbers) {
//        if (num == 3) {
//            countOf3 += 1;
//        } else if (num == 1) {
//            countOf1 += 1;
//        } else if (num == 9) {
//            countOf9 += 1;
//        }
//    }
//    System.out.println("3 occurs " + countOf3 + " times \n" +
//            "1 occurs " + countOf1 + " times \n" +
//            "9 occurs " + countOf9 + " times \n");
//    System.out.println("-----------------------------------------------------------------");
//    //-----------------------------------------------------------------
//
//    //Q3.Write a program to find the k largest elements in a given array. Elements in the array can be in any order.
//
//    int[] arrayOfNumbers = {1, 4, 17, 7, 25, 3, 100, 35};
//
//    int firstlargestElements = arrayOfNumbers[0];
//    for (int i = 0; i < arrayOfNumbers.length; i++) {
//        if (arrayOfNumbers[i] > firstlargestElements) {
//            firstlargestElements = arrayOfNumbers[i];
//        }
//    }
//    int secondlargestElements = 0;
//    for (int i = 0; i < arrayOfNumbers.length; i++) {
//        if (arrayOfNumbers[i] > secondlargestElements && arrayOfNumbers[i] < firstlargestElements) {
//            secondlargestElements = arrayOfNumbers[i];
//        }
//    }
//    int thirdlargestElements = 0;
//    for (int i = 0; i < arrayOfNumbers.length; i++) {
//        if (arrayOfNumbers[i] > thirdlargestElements && arrayOfNumbers[i] < secondlargestElements) {
//            thirdlargestElements = arrayOfNumbers[i];
//        }
//    }
//    System.out.println("3 largest elements of the said array are: \n " +
//            firstlargestElements + " " + secondlargestElements + " " + thirdlargestElements);
//    System.out.println("-----------------------------------------------------------------");
//    //-----------------------------------------------------------------
//
//
//    // Q4. Create a method to reverse an array of integers. Implement the method without creating a new array.
//    int[] arrOfNumbers = {5, 4, 3, 2, 1};
//    toReverse(arrOfNumbers);
//    System.out.println("\n-----------------------------------------------------------------");
//    //-----------------------------------------------------------------
//
//    // Q5. Write a menu driven Java program with following option:
//    // 1.Accept elements of an array
//    //2.Display elements of an array
//    //3.Search the element within array
//    //4.Sort the array
//    //5. To Stop the size of the array should be entered by the user.
//
//    ArrayList<Integer> listOfNumber = new ArrayList<>();
//    int choice;
//
//    do {
//        System.out.print("Enter your choice: ");
//        System.out.println("\n1.Accept elements of an array");
//        System.out.println("2.Display elements of an array");
//        System.out.println("3.Search the element within array");
//        System.out.println("4.Sort the array");
//        System.out.println("5.To Stop");
//
//        choice = scanner.nextInt();
//
//        switch (choice) {
//
//            case 1:
//                System.out.println("\nEnter size of the array: ");
//                int sizeOfArr = scanner.nextInt();
//
//                for (int i = 0; i < sizeOfArr; i++) {
//                    System.out.println("Enter the element in index " + i);
//                    int element = scanner.nextInt();
//                    listOfNumber.add(element);
//                }
//                break;
//
//            case 2:
//                System.out.println("This is The array you created: ");
//                System.out.println(listOfNumber);
//                break;
//
//            case 3:
//                System.out.println("Enter the element you want search for it :");
//                int elementToSearch = scanner.nextInt();
//                boolean found = false;
//
//
//                for (int i = 0; i < listOfNumber.size(); i++) {
//                    if (listOfNumber.get(i) == elementToSearch) {
//                        System.out.println("Element found in index " + i);
//                        found = true;
//                        break;
//                    }
//                }
//
//                if (!found) {
//                    System.out.println("Not Found");
//                }
//                break;
//
//            case 4:
//                for (int i = 0; i < listOfNumber.size(); i++) {
//                    for (int j = i + 1; j < listOfNumber.size(); j++) {
//                        if (listOfNumber.get(i) > listOfNumber.get(j)) {
//                            int tempNumber = listOfNumber.get(i);
//                            listOfNumber.set(i, listOfNumber.get(j));
//                            listOfNumber.set(j, tempNumber);
//                        }
//                    }
//                }
//
//                System.out.println("Your Array sorted: " + listOfNumber);
//                break;
//
//            case 5:
//                System.out.println("Program end");
//                break;
//
//            default:
//                System.out.println("enter choice just from 1 to 4");
//        }
//    } while (choice != 5);
//    System.out.println("\n-----------------------------------------------------------------");
//
//    //-----------------------------------------------------------------
//
//    //Q.6
//    System.out.println("Enter the minimum value of the range: ");
//    int minValue = scanner.nextInt();
//    System.out.println("Enter the maximum value of the range: ");
//    int maxValue = scanner.nextInt();
//    System.out.println("Enter the number of random numbers to generate: ");
//    int numberOfRandomNum = scanner.nextInt();
//    System.out.println("Random numbers within the specified range: ");
//    randomNumbers(minValue, maxValue, numberOfRandomNum);
//    System.out.println("\n-----------------------------------------------------------------");
//
//    //-----------------------------------------------------------------
//
//    //Q7.Write a program that checks the strength of a password. Create a method that evaluates a
//    // password based on criteria like length, inclusion of special characters, and
//    //uppercase/lowercase letters.
//
//    scanner.nextLine();
//    System.out.println("Enter a password: ");
//    String password = scanner.nextLine();
//
//    int point = 0;
//    point = checkLength(password, point);
//    point = checkSpecialCharacters(password, point);
//    point = checkUpperCaseLowerCase(password, point);
//
//    //Classify the password as strong (8 or more),
//    // moderately strong (5 or more), or weak
//    if (point >= 8) {
//        System.out.println("Password is strong ");
//    } else if (point >= 5) {
//        System.out.println("Password is moderately strong ");
//    } else {
//        System.out.println("Password is weak ");
//
//    }
//    System.out.println("\n-----------------------------------------------------------------");
//
//    //-----------------------------------------------------------------
//
//    // Q8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
//
//    System.out.println("Enter the number of Fibonacci terms to generate: ");
//    int numberInput = scanner.nextInt();
//    fibonacci(numberInput);
//
//}
//
//// Method for Question number 4
//public void toReverse(int[] arrOfNumbers) {
//
//    for (int i = arrOfNumbers.length - 1; i >= 0; i--) {
//        System.out.print(" " + arrOfNumbers[i]);
//    }
//}
//
//// Method for Question number 6
//public void randomNumbers(int minValue, int maxValue, int numberOfRandomNum) {
//    for (int i = 1; i <= numberOfRandomNum; i++) {
//        int randomInt = (int) (Math.random() * maxValue) + minValue;
//        System.out.print(" " + randomInt + "-");
//    }
//}
//
//// 3 Methods for Question number 7
//
//public int checkLength(String password, int point) {
//
//    if (password.length() == 6 || password.length() == 7) {
//        point += 2;
//    } else if (password.length() >= 8) {
//        point += 3;
//    }
//    return point;
//}
//
//public int checkSpecialCharacters(String password, int point) {
//    int specialChar = 0;
//    for (int i = 0; i < password.length(); i++) {
//        char ch = password.charAt(i);
//        if (!Character.isLetterOrDigit(ch)) {
//            specialChar += 1;
//        }
//    }
//    if (specialChar > 0) {
//        point += 2;
//    }
//    return point;
//}
//
//public int checkUpperCaseLowerCase(String password, int point) {
//    boolean isUpperPresence = false;
//    boolean isLowePresence = false;
//
//    for (int i = 0; i < password.length(); i++) {
//        char ch = password.charAt(i);
//        if (Character.isUpperCase(ch)) {
//            isUpperPresence = true;
//        }
//        if (Character.isLowerCase(ch)) {
//            isLowePresence = true;
//        }
//
//
//    }
//    if (isUpperPresence && isLowePresence) {
//        point += 3;
//    }
//    return point;
//}
//
//// Method for Question number 8
//public void fibonacci(int number) {
//    int firstTerm = 0;
//    int secondTerm = 1;
//    System.out.println("Fibonacci sequence with " + number + " terms:");
//    for (int i = 1; i <= number; i++) {
//        System.out.print(firstTerm + " ");
//        int nextTerm = firstTerm + secondTerm;
//        firstTerm = secondTerm;
//        secondTerm = nextTerm;
//    }
//}
void main() {
    Scanner scanner = new Scanner(System.in);
    // Q1.Write a program to find all of the longest word in a given dictionary.
    String[] words = {"cat", "dog", "red", "is", "am"};
    ArrayList<String> longestWordsList = new ArrayList<>();
    int longestWord = words[0].length();
    for (String word : words) {
        if (word.length() >= longestWord) {
            longestWordsList.add(word);
        }
    }
    System.out.println(longestWordsList);
    System.out.println("-----------------------------------------------------------------");
    //-----------------------------------------------------------------

    //Q2. Write a program that displays the number of occurrences of an element in the array.
    int[] numbers = {1, 1, 1, 3, 3, 5};
    int countOf1 = 0;
    int countOf3 = 0;
    int countOf9 = 0;
    for (int num : numbers) {
        if (num == 3) {
            countOf3 += 1;
        } else if (num == 1) {
            countOf1 += 1;
        } else if (num == 9) {
            countOf9 += 1;
        }
    }
    System.out.println("3 occurs " + countOf3 + " times \n" +
            "1 occurs " + countOf1 + " times \n" +
            "9 occurs " + countOf9 + " times \n");
    System.out.println("-----------------------------------------------------------------");
    //-----------------------------------------------------------------

    //Q3.Write a program to find the k largest elements in a given array. Elements in the array can be in any order.

    int[] arrayOfNumbers = {1, 4, 17, 7, 25, 3, 100, 35};

    int firstlargestElements = arrayOfNumbers[0];
    for (int i = 0; i < arrayOfNumbers.length; i++) {
        if (arrayOfNumbers[i] > firstlargestElements) {
            firstlargestElements = arrayOfNumbers[i];
        }
    }
    int secondlargestElements = 0;
    for (int i = 0; i < arrayOfNumbers.length; i++) {
        if (arrayOfNumbers[i] > secondlargestElements && arrayOfNumbers[i] < firstlargestElements) {
            secondlargestElements = arrayOfNumbers[i];
        }
    }
    int thirdlargestElements = 0;
    for (int i = 0; i < arrayOfNumbers.length; i++) {
        if (arrayOfNumbers[i] > thirdlargestElements && arrayOfNumbers[i] < secondlargestElements) {
            thirdlargestElements = arrayOfNumbers[i];
        }
    }
    System.out.println("3 largest elements of the said array are: \n " +
            firstlargestElements + " " + secondlargestElements + " " + thirdlargestElements);
    System.out.println("-----------------------------------------------------------------");
    //-----------------------------------------------------------------


    // Q4. Create a method to reverse an array of integers. Implement the method without creating a new array.
    int[] arrOfNumbers = {5, 4, 3, 2, 1};
    toReverse(arrOfNumbers);
    System.out.println("\n-----------------------------------------------------------------");
    //-----------------------------------------------------------------

    // Q5. Write a menu driven Java program with following option:
    // 1.Accept elements of an array
    //2.Display elements of an array
    //3.Search the element within array
    //4.Sort the array
    //5. To Stop the size of the array should be entered by the user.

    ArrayList<Integer> listOfNumber = new ArrayList<>();
    int choice;

    do {
        System.out.print("Enter your choice: ");
        System.out.println("\n1.Accept elements of an array");
        System.out.println("2.Display elements of an array");
        System.out.println("3.Search the element within array");
        System.out.println("4.Sort the array");
        System.out.println("5.To Stop");

        choice = scanner.nextInt();

        switch (choice) {

            case 1:
                System.out.println("\nEnter size of the array: ");
                int sizeOfArr = scanner.nextInt();

                for (int i = 0; i < sizeOfArr; i++) {
                    System.out.println("Enter the element in index " + i);
                    int element = scanner.nextInt();
                    listOfNumber.add(element);
                }
                break;

            case 2:
                System.out.println("This is The array you created: ");
                System.out.println(listOfNumber);
                break;

            case 3:
                System.out.println("Enter the element you want search for it :");
                int elementToSearch = scanner.nextInt();
                boolean found = false;


                for (int i = 0; i < listOfNumber.size(); i++) {
                    if (listOfNumber.get(i) == elementToSearch) {
                        System.out.println("Element found in index " + i);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Not Found");
                }
                break;

            case 4:
                for (int i = 0; i < listOfNumber.size(); i++) {
                    for (int j = i + 1; j < listOfNumber.size(); j++) {
                        if (listOfNumber.get(i) > listOfNumber.get(j)) {
                            int tempNumber = listOfNumber.get(i);
                            listOfNumber.set(i, listOfNumber.get(j));
                            listOfNumber.set(j, tempNumber);
                        }
                    }
                }

                System.out.println("Your Array sorted: " + listOfNumber);
                break;

            case 5:
                System.out.println("Program end");
                break;

            default:
                System.out.println("enter choice just from 1 to 4");
        }
    } while (choice != 5);
    System.out.println("\n-----------------------------------------------------------------");

    //-----------------------------------------------------------------

    //Q.6
    System.out.println("Enter the minimum value of the range: ");
    int minValue = scanner.nextInt();
    System.out.println("Enter the maximum value of the range: ");
    int maxValue = scanner.nextInt();
    System.out.println("Enter the number of random numbers to generate: ");
    int numberOfRandomNum = scanner.nextInt();
    System.out.println("Random numbers within the specified range: ");
    randomNumbers(minValue, maxValue, numberOfRandomNum);
    System.out.println("\n-----------------------------------------------------------------");

    //-----------------------------------------------------------------

    //Q7.Write a program that checks the strength of a password. Create a method that evaluates a
    // password based on criteria like length, inclusion of special characters, and
    //uppercase/lowercase letters.

    scanner.nextLine();
    System.out.println("Enter a password: ");
    String password = scanner.nextLine();

    int point = 0;
    point = checkLength(password, point);
    point = checkSpecialCharacters(password, point);
    point = checkUpperCaseLowerCase(password, point);

    //Classify the password as strong (8 or more),
    // moderately strong (5 or more), or weak
    if (point >= 8) {
        System.out.println("Password is strong ");
    } else if (point >= 5) {
        System.out.println("Password is moderately strong ");
    } else {
        System.out.println("Password is weak ");

    }
    System.out.println("\n-----------------------------------------------------------------");

    //-----------------------------------------------------------------

    // Q8. Create a method that generates the Fibonacci sequence up to a specified number of terms.

    System.out.println("Enter the number of Fibonacci terms to generate: ");
    int numberInput = scanner.nextInt();
    fibonacci(numberInput);

}

// Method for Question number 4
public void toReverse(int[] arrOfNumbers) {

    for (int i = arrOfNumbers.length - 1; i >= 0; i--) {
        System.out.print(" " + arrOfNumbers[i]);
    }
}

// Method for Question number 6
public void randomNumbers(int minValue, int maxValue, int numberOfRandomNum) {
    for (int i = 1; i <= numberOfRandomNum; i++) {
        int randomInt = (int) (Math.random() * maxValue) + minValue;
        System.out.print(" " + randomInt + "-");
    }
}

// 3 Methods for Question number 7

public int checkLength(String password, int point) {

    if (password.length() == 6 || password.length() == 7) {
        point += 2;
    } else if (password.length() >= 8) {
        point += 3;
    }
    return point;
}

public int checkSpecialCharacters(String password, int point) {
    int specialChar = 0;
    for (int i = 0; i < password.length(); i++) {
        char ch = password.charAt(i);
        if (!Character.isLetterOrDigit(ch)) {
            specialChar += 1;
        }
    }
    if (specialChar > 0) {
        point += 2;
    }
    return point;
}

public int checkUpperCaseLowerCase(String password, int point) {
    boolean isUpperPresence = false;
    boolean isLowePresence = false;

    for (int i = 0; i < password.length(); i++) {
        char ch = password.charAt(i);
        if (Character.isUpperCase(ch)) {
            isUpperPresence = true;
        }
        if (Character.isLowerCase(ch)) {
            isLowePresence = true;
        }


    }
    if (isUpperPresence && isLowePresence) {
        point += 3;
    }
    return point;
}

// Method for Question number 8
public void fibonacci(int number) {
    int firstTerm = 0;
    int secondTerm = 1;
    System.out.println("Fibonacci sequence with " + number + " terms:");
    for (int i = 1; i <= number; i++) {
        System.out.print(firstTerm + " ");
        int nextTerm = firstTerm + secondTerm;
        firstTerm = secondTerm;
        secondTerm = nextTerm;
    }
}