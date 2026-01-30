
public class thread_1 {

    public static void main(String[] args) {

        A ob = new A();
        B ob1 = new B();
        ob.start();
        ob1.start();
    }

}

class A extends Thread {

    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println("In A" + i);
        }
        System.out.println("End of loop A");
    }
}

class B extends Thread {

    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println("In B" + i);
        }
        System.out.println("End of loop B");
    }
}
