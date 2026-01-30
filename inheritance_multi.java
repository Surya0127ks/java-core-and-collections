
public class inheritance_multi {

    public static void main(String[] args) {
        C ob = new C();
        ob.show();
        ob.hello();
    }
}

interface A {

    void show();

}

interface B {

    void hello();
}

class C implements A, B {

    public void show() {
        System.out.println("using intreface A");
    }

    public void hello() {
        System.out.println("using interface B");

        
    }
}
