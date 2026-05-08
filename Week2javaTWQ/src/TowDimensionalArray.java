void main() {
//    int[][] myNumbers = { {1, 4, 2}, {3, 6, 8, 5, 2} };
//
//    for (int row = 0; row < myNumbers.length; row++) {
//        for (int col = 0; col < myNumbers[row].length; col++) {
//            System.out.println("myNumbers[" + row + "][" + col + "] = " + myNumbers[row][col]);
//        }
//    }
//
//
//
//    for (int[] row : myNumbers) {
//        for (int num : row) {
//            System.out.println(num);
//        }
//    }
    int[][] arrNumbers = { {1, 2, 3}, {4,5,6} ,{7,8,9}};
    for (int i = 0 ; i < arrNumbers.length;i++){
        for (int j = i ; j < arrNumbers.length;j++){
            System.out.println("|---|---|---|");
            System.out.println("|-----------|");
            for (int x = j ; x < arrNumbers.length;x++){
                System.out.println("| " + arrNumbers[i][j] + " | " + arrNumbers[j][x] + " | " + arrNumbers[j][x] + " |");
            }
            System.out.println("|-----------|");
        }
        System.out.println("|---|---|---|");
    }
//    System.out.println("|---|---|---|");
//    System.out.println("| " + 1 + " | " + 2 + " | " + 3 + " |");
//    System.out.println("|-----------|");
//    System.out.println("| " +4+ " | " + 5 + " | " + 6+ " |");
//    System.out.println("|-----------|");
//    System.out.println("| " + 7 + " | "+ 8 + " | " + 9 + " |");
//    System.out.println("|---|---|---|");

}