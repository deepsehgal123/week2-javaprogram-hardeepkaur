package javaprogramme;

public class Class5 {
    int number1;
    int number2;

    Class5(int number1, int number2){
        this.number1 = number1;
        this.number2 = number2;

    }

    void add(){
        int sum = number1 + number2;
        System.out.println("Adding" + number2 + " from"+ number1 + " gives:" + sum);

    }
void subtract(){
        int difference = number1 - number2;
        System.out.println("Subtracting" + number2 + "from" + number1 + "gives: "+ difference);
    }

    static void multiply(int a, int b){
        int product = a*b;
        System.out.println("Multiplying" + a+" and"+ b+ " gives "+ product);
    }
    static void divide(int a, int b){
        if (b != 0){

            double result = ( double) a / b;
            System.out.println("Cannot divide by Zero ");
        }
    }

     public static void main(String[] args) {
        Class5 calc = new Class5 (10,2);
        calc.add();
        calc.subtract();

        Class5.multiply(10,2);
        Class5.divide(10,2);
    }
}
