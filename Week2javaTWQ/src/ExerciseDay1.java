void main() {

    // Q1
    int[] numbers = {50,50,22,2,500};
    System.out.println(numbers[0] == numbers[numbers.length-1]);

    //Q2
    int[] ArrayOfNumbers= {1,4,17,7,25,3,100};
double average = 0;
double sum =0;

    ArrayList<Integer> largestNumber = new ArrayList<>();
    for (int number: ArrayOfNumbers) {
        sum += number;

    }
    average = sum/ArrayOfNumbers.length;
    for(int i = 0 ; i<ArrayOfNumbers.length ; i++){
        if (ArrayOfNumbers[i] > average ){
            largestNumber.add(ArrayOfNumbers[i]);
        }
    }
    System.out.println("The average of the said array is: " +average+ " The numbers in the said array that are greater than the average are "
    + largestNumber );

// Q3


    ArrayList<Integer> numberArr = new ArrayList<>();
    numberArr.add(20);
    numberArr.add(30);
    numberArr.add(40);
    int largerNum = numberArr.get(0);
    for(int number :numberArr){
        if (number>numberArr.get(numberArr.size()-1)){
            largerNum = number;
        }else if (number<numberArr.get(numberArr.size()-1)){
            largerNum = numberArr.get(numberArr.size()-1);
        }
    }

    System.out.println("Larger value between firs and last element: "+ largerNum);

    //Q4
    int firstElement = numberArr.get(0);
    int lastElement = numberArr.size() - 1;
    numberArr.set(0, numberArr.get(lastElement));
    numberArr.set(lastElement, firstElement);

    System.out.println("New array after swapping the first and last elements:" + numberArr);
// Q5
    int[] arrayOfnumber = {2,3,40,1,5,9,4,10,7};
    ArrayList<Integer> oddNumbers = new ArrayList<>();
    ArrayList<Integer> evenNumbers = new ArrayList<>();
    ArrayList<Integer> resultArray = new ArrayList<>();

    for (int i = 0 ; i < arrayOfnumber.length ; i++){
        if (arrayOfnumber[i] % 2 != 0){
            oddNumbers.add(arrayOfnumber[i]) ;
        }else {
            evenNumbers.add(arrayOfnumber[i]);        }
    }

        resultArray.addAll(oddNumbers);
    resultArray.addAll(evenNumbers);
    System.out.println(resultArray);

    // Q6
    int[] array1 = {2,3,6,6,4};
    int[] array2 = {2,3,6,6,4};
boolean isEquality = true;

if (array1.length == array2.length){
    for (int i = 0 ; i < array1.length ; i++){
        if(array1[i] != array2[i]){
            isEquality = false;
            break;

        }
    }
}
    System.out.println(isEquality);
}