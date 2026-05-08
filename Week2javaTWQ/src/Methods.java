void main() {

    Scanner input = new Scanner(System.in);
    boolean exit = true ;
    boolean taskComplete = false ;
    ArrayList<String> userList = new ArrayList<> ();
    ArrayList<String> completeTask = new ArrayList<> ();
    ArrayList<String> notComplete = new ArrayList<> ();


    while(exit) {
        System.out.println("Enter task or q to exit :");
        String task = input.nextLine();
        if (task.equalsIgnoreCase("q")) {
            exit = false;
        } else {
            System.out.println("do you complete the task ? y/n ");
            String choice = input.nextLine();
            if (choice.equalsIgnoreCase("y")) {
                taskComplete = true;
                completeTask.add(task);
                userList.add(task);
            }else {
                notComplete.add(task);
                userList.add(task);
            }

        }
    }
    System.out.println("witch task you want show? Enter 1 to show all task 2 to Complated task And 3 for not complated task");
    int num = input.nextInt();
    switch (num){
        case 1 :
            showAllTassk(userList);
            break;
        case 2:
            complitedTaask(completeTask);
           break;
        case 3:
            notComplitedTaask(notComplete);
            break;

    }


}
 public void complitedTaask (ArrayList<String> complatedTak){
     for (String list : complatedTak) {
         System.out.println("- "+list);
     }
 };
public void notComplitedTaask (ArrayList<String> notComplatedTak){
    for (String list : notComplatedTak) {
        System.out.println("- "+list);
    }
};
static void showAllTassk(ArrayList<String> userList){
    for (String list : userList) {
        System.out.println("- "+list);
    }
}

//   numberMethod();
//
//    printInfo(27,3,"SARA");
//    printInfo(27,3);


//    System.out.println("enter your age: ");
//    int age = scanner.nextInt();
//    System.out.println("enter the id: ");
//    int id = scanner.nextInt();
//    scanner.nextLine();
//    System.out.println("enter your name: ");
//    String  name = scanner.nextLine();
//    printInfo(age,id,name);

//    System.out.println(" enter an odd number");
//    int num = scanner.nextInt();
//    System.out.println( returnOddNumber(num));


//}
//public Object returnOddNumber (int num ){
//    String  msg = "";
//    if (num % 2 != 0 ){
//msg = " that is an odd number";
//        return num + msg ;
//    }
//    else {
//        msg = "that is not an odd number";
//        return msg;
//    }
//}

//public  void numberMethod () {
//
//    System.out.println("Hello from Method");
//
//    for (int i = 1 ; i <= 10; i++){
//        System.out.println("Number: " + i );
//    }
//}
//public void printInfo (int age, int id,String name){
////    System.out.println("age: "+ age + " id: "+ id + " name: "+ name);
//    for (int i = 1 ; i < 10 ; i++){
//        System.out.println("print"+ i);
//    if(i==5){
//        return ;
//    }
//  }
//
//
//}

//public void printInfo (int age, int id){
//    System.out.println("2age: "+ age + " id: "+ id );
//}
