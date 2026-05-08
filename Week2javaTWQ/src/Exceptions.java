void main() {
    Scanner scanner = new Scanner(System.in);

//    System.out.println("enter a number");
//    try {
//        int num = scanner.nextInt();
//        scanner.nextLine();
//        System.out.println(num);
//        int[] numbers = {1,4,77,9};
//        System.out.println(numbers[num]);
//        System.out.println("enter you name");
//        String name = scanner.nextLine();
//        System.out.println(name.charAt(num));
//    } catch (InputMismatchException e ) {
//        System.out.println("only enter number");
//    }catch (ArrayIndexOutOfBoundsException e){
//        System.out.println(e.getMessage());
//    }catch (Exception e){
//        System.out.println("2 " +e.getMessage());
//    }
//    try {
//        int a = 30, b = 0;
//        int c = a/b;  // cannot divide by zero
//        System.out.println ("Result = " + c);
//    }
//    catch(ArithmeticException e) {
//        System.out.println (e.getMessage());
//    }

//    try {
//        System.out.print("enter your name: ");
//        Object name = scanner.nextLine();
//            System.out.print("Enter your age: ");
//            String name2 = "nullll";
//        System.out.println(name2.equals(name));
//
//            int age = scanner.nextInt();
//            int yearsToQuit = 60 - age;
//            System.out.println("You have " + yearsToQuit + " years until quit");
//
//    } catch (InputMismatchException e) {
//        System.out.println(" Please enter  valid integer number");
//    } catch (IllegalArgumentException e) {
//        System.out.println("eror: " + e.getMessage());
//    } catch (NullPointerException e) {
//        System.out.println("error:" + e.getMessage());
//    } catch (ArithmeticException e) {
//        System.out.println(e.getMessage());
//    } catch (Exception e) {
//        System.out.println("error: " + e.getMessage());
//    }finally {
//        System.out.println("program ending");
//    }
//    System.out.println("enter your age");
//    int age = scanner.nextInt();
//    try {
//        onlyNumber(age);
//    } catch (Exception e) {
//        System.out.println(e.getMessage());
//    }
//
//    System.out.println("enter number");
//    int numberr = scanner.nextInt();
//    divide(numberr);



    try {
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();

        System.out.print("Enter second number: ");
        int b = scanner.nextInt();

        divideNumbers(a, b);

    } catch (InputMismatchException e) {
        System.out.println(" Please enter numbers only!");

    } catch (Exception e) {
        System.out.println(" Error: " + e.getMessage());
    }

scanner.nextLine();

    System.out.print("Enter password: ");
    String password = scanner.nextLine();
    try {
        checkPassword(password);
        System.out.println(password +" your password is valid");
    } catch (Exception e) {
        System.out.println("error: " + e.getMessage());
    }
}
public void checkPassword(String password) throws Exception {
    if (password.length() < 8) {
        throw new Exception("Password must be at least 8 characters");
    }
    boolean hasNumber = false;
    for (int i = 0; i < password.length(); i++) {
        if (Character.isDigit(password.charAt(i))) {
            hasNumber = true;
            break;
        }
    }
    if (!hasNumber) {
        throw new Exception("Password must contain a number");
    }
}
public static void divideNumbers(int a, int b) {
    int result = a / b;
    System.out.println("Result: " + result);
}



