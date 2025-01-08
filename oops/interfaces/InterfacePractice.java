// program on interfaces using `interface` keyword and `implements` keyword
package oops.interfaces;

interface TestInterface {
    int X = 10;  // implicitly public static final
    void meth1(); // implicitly public abstract
    void meth2();
    static void meth3() {
        System.out.println("Meth3 of Test");
    }
}

interface Test2Interface extends TestInterface {
    void meth4();
}

class MyClass implements Test2Interface {
    @Override
    public void meth1() { System.out.println("Meth1"); }
    
    @Override
    public void meth2() { System.out.println("Meth2"); }
    
    @Override
    public void meth4() { System.out.println("Meth4"); }
}

public class InterfacePractice {
    public static void main(String[] args) {
        System.out.println(TestInterface.X);
        // TestInterface.X='213';   // error: cannot assign a value to final variable X
        TestInterface.meth3();
        
        MyClass obj = new MyClass();
        obj.meth1();
        obj.meth2();
        obj.meth4();
    }
}