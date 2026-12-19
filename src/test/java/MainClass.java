import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MainClass {
    public static void main(String[] args) {

        //Arrays- to store multiple value of the same datatype (String, int, boolen, customType)
        String[] students = {"Adam", "Amerin", "Rayhan", "Nusret", "Sobuj"};
//        String[][] TwoDArray = {
//                {"Adam", "Amerin", "Rayhan", "Nusret", "Sobuj"},
//                {"Adam", "Amerin", "Rayhan", "Nusret", "Sobuj"},
//                {"Adam", "Amerin", "Rayhan", "Nusret", "Sobuj"},
//                {"Adam", "Amerin", "Rayhan", "Nusret", "Sobuj"}
//        };




        int[] grades = {90,88,91,98,99};

        //i++: increment i by 1, Future: i by 2, i by 5
        //i+=number: i increases by 2 or any other number
        int sizeOfStudentArray = students.length;
//        System.out.println("Length of student array: "+sizeOfStudentArray);

        for(int i=0; i < sizeOfStudentArray; i++){
//            System.out.println("Student no: " + (i+1) + " is " + students[i]);

//            System.out.println(students[i] + " scored: " + grades[i]);
//            System.out.println("Print i's value: " +  i + " square of i is: " + i*i);
        }

//        Functions functions = new Functions(); //class ob


//        Functions functions = new Functions(); //creating object for Functions class.
        // the word 'functions' is called reference variable
//        System.out.println("The value of isEven methoed: " + isEven(25));
//        System.out.println(isEven(200));

        int num2 = 4 % 2; //1 - remainder of a division

        //If a number is divisible by 2 == it is an even number
        //If a number is not divisible by 2 == it is an odd number
//        System.out.println("Print the result: " +  num2);

        // Functions functions = new Functions();

        //This a vehicle object we created
        Vehicle vehicle = new Vehicle("Honda",
                "Black",
                "Civic",
                2021);

        Vehicle vehicle1 = new Vehicle();

        vehicle.introduceYourVehicle();

        Vehicle vehicle2 = new Vehicle("Honda",
                "Blue",
                "Pilot");


        ElectricVehicle electricVehicle = new ElectricVehicle("Battery",
                "itCanFLy",false, new String[]{"abc", "steeringWheel"});

//        int j=0;
//        while (j<10){
//            System.out.println("J's value is: " + j);
//            j++;
//        }

        //Find the largest number in int[] nums = {4, 17, 9, 23, 6}; with a for-each loop.

// While loop
        for (int a=0; a < 10; a++){
            System.out.println("print a's value: " + a);
        }

        int countdown = 1;
        while (countdown <= 5) {
            System.out.println(countdown);//3,2, 1
            countdown++;//3-1=2, 2-1=1,1-1=0
        }

//  Use a while loop to find how many times you can cut in half 1,000 before it drops below 1.
//        1000/2=500/2=250
        int givenNumber = 1000;
        int counter =0;
        while (givenNumber > 0) {
           givenNumber = givenNumber / 2;
           counter++;
        }
        System.out.println("The number of times the given number can be cut in half is "+ counter);



        System.out.println("Happy New Year!!");


        findBiggest(3,5);
        compareNum(4,7);

//        List and hasMap
//        -single variable,
//            -Array - lets you store multiple value of the same type
//                myltiple value of different type,
//                ArrayList


      //creating an object of ArrayList class
        List<Integer> list = new ArrayList<>();
        //add, update remove, get (
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("The elements in my list are: " + list); //[10, 20, 30, 40,50]

        System.out.println("get 1 returns: " + list.get(3));
        list.remove(3);
        System.out.println("The elements in my list are: " + list);

        // Create a HashMap object
        HashMap<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("secret", "abc123");
        headers.put("userName", "json123");
        headers.put("Passwrod", "2233");

//Convert a String to Uppercase and Lowercase

        String word = "Playwright";
        System.out.println("Uppercase: " + word.toUpperCase());
        System.out.println("Lowercase: " + word.toLowerCase());
        //Homework: study string related methods.
        //Count the Number of Characters in a String = letters = char
        System.out.println("The length of the word: " + word.length());

        for (int i = 0; i < word.length(); i++) {
            System.out.println(word.charAt(i));
        }
        int count=0;

        //Count the Occurrences of a Character - hom many times a letter appear in word
// target = p
        word = word.toLowerCase();
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i)== 'p'){
                count++;
            }
        }
        System.out.println("how many times P appeared: " + count);

        String word2 = "Banana";
// target letter = n

        HashMap<Character, Integer> map = new HashMap<>();
        //key-value

        for (int i = 0; i < word2.length(); i++) {
             char eachLetter = word2.charAt(i);
            if (!map.containsKey(eachLetter)){
                map.put(eachLetter, 1);
            } else  {
                int value = map.get(eachLetter);
                value++;
                map.put(eachLetter, value);
            }
        }

        System.out.println("The map values are: " + map);

        System.out.println(word2.charAt(3));


    } //main method ends here

    //Write a Function to compare 2 integers and return the biggest one.

    public static int findBiggest(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static int compareNum(int a, int b) {
        return Math.max(a, b);
    }


    public static void personDetails(String name, int age, String location){
        System.out.println(name + "My name is: " + name );
        System.out.println("My age is: " + age);
        System.out.println("My Location is: " + location);

    }






//Week2.2, Q-12
    //12.	Write a method named isEven that accepts an int parameter
// and returns true if the number is even; otherwise, it returns false.

    public static boolean isEven(int inputNumber){
        int inputValue = getANumber(inputNumber);

        if(inputValue % 2 == 0){
            return true;
        }else
            return false;


    }

    public static int getANumber(int num){
        return num;
    }

}


// Explain Constructor VS regular method?
// Send your reply in the chat (privately)

/** 1. A constructor is a special method used to initialize objects/variables of a class.

 * 2. Main differences between a constructor and regular method is--
 *  a constructor initialize an object when created
 *  and a method performs an action when called
 *
 * 3. A constructor initializes a new object for a class
 *
 * whereas method
 * is an action object performs after it is called
 */
