void main() {

    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    System.out.println("==============================");
    System.out.println(" \uD83C\uDFAE Tic Tac Toe GAME \uD83C\uDFAE ");
    System.out.println("------------------------------");
    System.out.println("GAME START...");
    System.out.println("==============================");
    System.out.println("Your Name? ");
    String name = scanner.nextLine();
    System.out.println("Welcom " + name + " you'll play with computer \uD83E\uDD16");
    System.out.println("You are 'X' ");
    System.out.println("Computer is 'O' ");
    int choice;
    while (true) {
        try {
            System.out.println("Choice number 1 to Play one round Or 2 Play 3 round");
            choice = scanner.nextInt();
            if (choice != 1 && choice != 2) {
                System.out.println("please choose only 1 or 2");
                continue;
            }
            break;
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! enter number only");
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    int rounds = 1;

    if (choice == 2) {
        rounds = 3;
    }
    int countOfXwins = 0;
    int countOfYwins = 0;
    int currentRound = 0;

    while (currentRound < rounds && countOfXwins < 2 && countOfYwins < 2) {
        System.out.println("==============================");
        System.out.println("Round: " + (currentRound + 1));

        String[][] arr = {{"1", "2", "3"}, {"4", "5", "6"}, {"7", "8", "9"}};

        boolean running = true;
        while (running) {

            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {

                    System.out.print(arr[i][j] + " | ");

                }
                System.out.println();
            }
            int numberFromUser;
            while (true) {
                try {
                    System.out.println("Enter position to put X:");
                    numberFromUser = scanner.nextInt();
                    if (numberFromUser < 1 || numberFromUser > 9) {
                        System.out.println("Invalid input enter a number (1-9):");
                        continue;
                    }
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! enter number only  (1-9)");
                    scanner.nextLine();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }

            int row = (numberFromUser - 1) / 3;
            int col = (numberFromUser - 1) % 3;

            if (arr[row][col].equals("X") || arr[row][col].equals("O")) {
                System.out.println("already take. choice available number to try again");
                continue;
            }

            arr[row][col] = "X";

            if (winningCases(arr)) {
                System.out.println("\uD83C\uDFC6 Congrats " + name + " Your wins!\uD83C\uDFC6");
                countOfXwins += 1;
                break;
            }


            while (true) {
                int randomNumber = random.nextInt(9) + 1;
                row = (randomNumber - 1) / 3;
                col = (randomNumber - 1) % 3;
                if (!arr[row][col].equals("X") && !arr[row][col].equals("O")) {
                    arr[row][col] = "O";
                    System.out.println("Computer chose: " + randomNumber);
                    break;
                }
            }
            if (winningCases(arr)) {
                System.out.println("Ops! Computer \uD83E\uDD16 wins!");
                countOfYwins += 1;
                break;
            }
            boolean full = true;
            for (int i = 0; i < arr.length; i++) {
                for (int j = 0; j < arr[i].length; j++) {
                    if (!arr[i][j].equals("X") && !arr[i][j].equals("O")) {
                        full = false;
                    }
                }
            }
            if (full) {
                System.out.println("It's a Draw");
                break;
            }

        }
        currentRound++;
    }

    System.out.println("==============================");

    System.out.println("Game Over");
    System.out.println("X wins: " + countOfXwins);
    System.out.println("Y wins: " + countOfYwins);
}


boolean winningCases(String[][] arr) {

// {1 ,2 ,3}
    if (arr[0][0].equals(arr[0][1]) && arr[0][1].equals(arr[0][2])) return true;

// {4 ,5 ,6}
    if (arr[1][0].equals(arr[1][1]) && arr[1][1].equals(arr[1][2])) return true;

// {7 ,8 ,9}
    if (arr[2][0].equals(arr[2][1]) && arr[2][1].equals(arr[2][2])) return true;

// {1 ,4 ,7}
    if (arr[0][0].equals(arr[1][0]) && arr[1][0].equals(arr[2][0])) return true;

// {2 ,5 ,8}
    if (arr[0][1].equals(arr[1][1]) && arr[1][1].equals(arr[2][1])) return true;

// {3 ,6 ,9}
    if (arr[0][2].equals(arr[1][2]) && arr[1][2].equals(arr[2][2])) return true;

// {1 ,5 ,9}
    if (arr[0][0].equals(arr[1][1]) && arr[1][1].equals(arr[2][2])) return true;

// {3 ,5 ,7}
    if (arr[0][2].equals(arr[1][1]) && arr[1][1].equals(arr[2][0])) return true;

    return false;
}