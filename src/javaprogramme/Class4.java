package javaprogramme;

public class Class4 {
    int instanceVar1 = 30;
    int instanceVar2 = 40;
    static int staticVar1 = 50;
    static int staticVar2 = 60;


    void instanceMethod(){
        System.out.println("Inside Instance Method:");

        System.out.println("Instance Variable1: " + instanceVar1);
        System.out.println("Instance Variable2: " + instanceVar2);
        System.out.println("Static Variable1: " + staticVar1);
        System.out.println("Static Variable2: " + staticVar2);
        System.out.println("------------------------------");
    }

    static void staticMethod(){
        System.out.println("Inside static Method:");
        System.out.println("Static Variable 1: " + staticVar1);
        System.out.println("Static Variable 2: " + staticVar2);



        Class4 obj = new Class4 ();
        System.out.println("Static Variable 1: " +obj.instanceVar1);
        System.out.println("Static Variable 2:" +obj.instanceVar2 );
        System.out.println("--------------------------------");

    }

    public static void main(String[] args) {
        staticMethod();

        Class4 obj = new Class4 ();
        obj. instanceMethod();

    }


}
