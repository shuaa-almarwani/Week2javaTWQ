void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

//    String[] names = {"sarah", "ahmed", "shuaa", "ALhanof", "norah", "nuha", "Nada"};
//
//
    int lenth = 0;
    String tallestName = "";
//    for (int i = 0 ; i < names.length; i++){
//        if (names[i].length() > lenth){
//            lenth = names[i].length();
//            tallestName = names[i];
//        }
//        }
//    System.out.println("The longest name is " + tallestName + " with " + lenth + " letters" );
//

    // for-each
//    for (String name : names) {
//        if (name.length() > lenth) {
//            lenth = name.length();
//            tallestName = name;
//        }
//    }
//    System.out.println("The longest name is " + tallestName + " with " + lenth + " letters");
//    for (String name : names) {
//        if (name.toLowerCase().startsWith("n")) {
//            System.out.println(name);
//
//        }
//    }

    ArrayList<String> colors = new ArrayList<>();
    colors.add("red");
    colors.add("black");
    colors.add("green");
    colors.add("blue");
//    System.out.println(colors);

    colors.set(1, "white");
    colors.remove(2);
//    System.out.println(colors);


//    ArrayList<Integer> numbers = new ArrayList<>();
//    numbers.add(5);
//    numbers.add(10);
//    numbers.add(15);
//    numbers.add(1);
//    numbers.add(30);
//    ArrayList<Integer> oddNumbers = new ArrayList<>();
//    ArrayList<Integer> evenNumbers = new ArrayList<>();
//    for (int number : numbers) {
//        if (number % 2 == 0) {
//            evenNumbers.add(number);
//        } else {
//            oddNumbers.add(number);
//        }
//    }
//    System.out.println("odd Numbers: " + oddNumbers);
//    System.out.println("even Numbers: " + evenNumbers);
//    System.out.println("enter name or Q to STOPE the program");
//    String name = scanner.nextLine();
//    ArrayList<String> allNames = new ArrayList<>();
//    ArrayList<String> nameWith3letters = new ArrayList<>();
//    ArrayList<String> nameWith4letters = new ArrayList<>();
//    ArrayList<String> nameMoreOrLess3And4 = new ArrayList<>();
//    for (int i = 1; i > 0; i++) {
//        allNames.add(name);
//        if (name.equalsIgnoreCase("q")) {
//            break;
//        }
//        System.out.println("enter name or Q to STOPE the program ");
//        name = scanner.nextLine();
//
//        if (name.equalsIgnoreCase("q")) {
//            break;
//        } else {
//            if (name.length() == 3) {
//                nameWith3letters.add(name);
//            } else if (name.length() == 4) {
//                nameWith4letters.add(name);
//            } else {
//                nameMoreOrLess3And4.add(name);
//            }
//        }
//        allNames.add(name);
//    }
//    System.out.println("name With3 letters: " + nameWith3letters);
//    System.out.println("name With 4 letters" + nameWith4letters);
//    System.out.println("name MoreOrLess 3 And 4 :" + nameMoreOrLess3And4);
//    System.out.println("All names: "+   allNames);

    int sum = 0;
    while (true) {
        int num = scanner.nextInt();
        if (num > 0) {
            for (int j = 1; j <= num; j++) {
                sum = j + num;
            }
            break;
        } else {
            System.out.println("enter even number ");
        }
    }
    System.out.println(sum);
//    ArrayList list = new ArrayList()
}





