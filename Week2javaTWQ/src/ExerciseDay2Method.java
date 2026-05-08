void main() {
    Scanner scanner = new Scanner(System.in);
    //   Q1
    smallestNumber();
    // Q2
    isNegativeOrPositive();

    // Q3
    checkPassword();

}

public void smallestNumber() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Input the first number: ");
    int number1 = scanner.nextInt();
    int smallestNum = number1;
    System.out.println("Input the second number: ");
    int number2 = scanner.nextInt();
    System.out.println("Input the third number: ");
    int number3 = scanner.nextInt();

    if (number2<smallestNum ) {
        smallestNum = number2;
    }  if (number3<smallestNum ) {
        smallestNum = number3;
    }
    System.out.println("The smallest value is: " + smallestNum);

}

public void isNegativeOrPositive() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter a number: ");
    int number = scanner.nextInt();

    if (number > 0) {
        System.out.println(number + " is a positive number");
    } else if (number == 0) {
        System.out.println("The number is Zero");
    } else {
        System.out.println(number + " is negative number");

    }

}
public void checkPassword() {
    Scanner scanner = new Scanner(System.in);
    boolean valid = false;

    System.out.println("1-A password must have at least eight characters.");
    System.out.println("2-A password consists of only letters and digits.");
    System.out.println("3-A password must contain at least two digits");
    System.out.println("Input a password (You are agreeing to the above Terms and conditions): ");

    String passWord = scanner.nextLine();

    while (!valid) {
        int contain2digits = 0;

        if (passWord.length() < 10) {
            System.out.println("A password must have at least eight characters.");
        } else if (!passWord.matches("^[a-zA-Z0-9]+$")) {
            System.out.println("A password consists of only letters and digits.");
        } else {

            for (int i = 0; i < passWord.length(); i++) {
                if (Character.isDigit(passWord.charAt(i))) {
                    contain2digits++;
                }
            }

            if (contain2digits >= 2) {
                System.out.println("Password is valid: " + passWord);
                valid = true;
            } else {
                System.out.println("A password must contain at least two digits");
            }
        }

        if (!valid) {
            System.out.println("try again");
            passWord = scanner.nextLine();
        }
    }
}