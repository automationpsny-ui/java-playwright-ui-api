public class Functions {

    public Functions(){}
    /** java functions, operators, parameter,
     * argument, function's return type, and how
     * to store functions value in a variable. */

    //this is a single line comment.

    //TODO: make sure everyone understand the above topic
    //java operators: =, +, -, *, / (kind 1)
    // logical operator: &&, || (AND & OR)
    //Comparison: ==, >, <, >=, <=, !=

    //Learning conditionals in java: if, else, else if, statements
    //15.	Write an if-else statement that prints Pass if score is 70 or higher and Try again otherwise.

    public static String gradeStudents(int score){

        if(score >= 70 && score < 80){
            return "grade: D";

        }else if(score >= 80 && score < 90){
            return "grade: B ";

        }
        else if(score >= 90 && score < 100 ){
            return "Grade A";

        }
        else if(score == 100){
            return "Grade A+";

        }
        else if(score > 100){ //anything but 100 - not equal to 100
            return "Ask your prof to look at your paper again";

        }
        else if(score == 10 || score == 69){ //anything but 100 - not equal to 100
            return "either way you failed";

        }
        else {
            return "Try again";

        }

    }
}
