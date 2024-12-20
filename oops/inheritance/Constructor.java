package oops.inheritance;

class Parent1 {
    public Parent1() {
        System.out.println("Parent Constructor");
    }
}

class Child1 extends Parent1 {
    public Child1() {
        System.out.println("Child Constructor");
    }
}

class GrandChild1 extends Child1 {
    public GrandChild1() {  // Fixed method name from GrandChild1 to GrandChild
        System.out.println("Grand Child Constructor");
    }
}

public class Constructor {  // Changed from constructor to Constructor
    @SuppressWarnings("unused")
    public static void main(String[] args) {
        Parent1 p = new Parent1();
        System.out.println("-----------------");
        Child1 c = new Child1();
        System.out.println("-----------------");
        GrandChild1 gc = new GrandChild1();
    }
}