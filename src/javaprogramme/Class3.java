package javaprogramme;

public class Class3 {
    int instanceVar = 30;
    static int staticVar = 50;


    void instanceMethod() {
        System.out.println("Inside instance method:");
        System.out.println(" Instance Variable: "+ instanceVar);
        System.out.println(" Static variable:" + staticVar);
        System.out.println("---------------");

    }
    static void staticMethod() {
        System.out.println("Inside static method:");
        System.out.println("Static Variable:" + staticVar);

        Class3 obj = new Class3();
        System.out.println("Instance Varable via object:" + obj.instanceVar);
        System.out.println("------------------------------");

    }

    public static void main(String[] args ){
        staticMethod();


        Class3 obj = new Class3();
        obj.instanceMethod();
    }



    }


