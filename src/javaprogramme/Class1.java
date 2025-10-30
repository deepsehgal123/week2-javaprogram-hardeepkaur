package javaprogramme;

public class Class1 {
    int number1 = 10;
    String message = "Hello";

    public void display() {

        System.out.println("Number: " + number1 + ",  Message " + message);
    }

    public static void main(String[] args) {
       Class1 obj = new Class1();
       obj.display();
    }

}
