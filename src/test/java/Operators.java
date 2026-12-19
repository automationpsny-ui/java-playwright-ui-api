public class Operators {

    //java operators: =, +, -, *, / (kind 1), % (modulus)
    // logical operator: &&, || (AND & OR)
    //Comparison: ==, >, <, >=, <=

    //Learning conditionals in java: if, else, else if, statements

    //If a number is divisible by 2, it is an even number
    //If a number is not divisible by 2, it is an odd number

public void ifElsePractice(){

    String myCountryName;
    myCountryName = "USA";
    if(myCountryName == "USA"){ //resolves to false
        System.out.println("My country name is " + myCountryName);
    }
}

    public int multiplicationFunction(int n1,
                                       int n2,
                                       int n3){

    int result;
    result = n1*n2*n3;

    return result;
    }

    public int divideFunction(int n1, int num2){

        int result;

        result = n1/num2;
        return result;
    }

    public int addNumbers(int a, int b) {
        //block- beginning to end of curly braces
        //what is functions' argument
        a = a*a;
        return a + b;
    }


}
