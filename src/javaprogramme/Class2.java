package javaprogramme;

public class Class2 {
    static int num1 = 20;
    static int num2 = 30;

    static void displayVlaues() {
        System.out.println("The value of num1 is: " + num1);
        System.out.println("The value of num2 is: " + num1);
        System.out.println("Sum of num1 and num2: " +(num1 + num2) );

    }

    public static void main(String[] args) {
        Class2 Obj= new Class2();
        displayVlaues();



    }

}
