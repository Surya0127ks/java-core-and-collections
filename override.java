
public class override {

    public static void main(String[] args) {
        B ob = new B();
        ob.show();
    }
}

class A {

    void show() {
        System.out.println("from class A");
    }
}

class B extends A {

    void show() {
        System.out.println("In class B");
        super.show();
    }
}
