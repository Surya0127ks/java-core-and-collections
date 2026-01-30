
public class thraed_run {

    public static void main(String[] args) {
        Thread t1 = new Thread(new A());
        Thread t2 = new Thread(new B());
        t1.start();
        t2.start();
    }

}

class A implements Runnable {

    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println("In A" + i);
        }
        System.out.println("End of loop A");
    }
}

class B implements Runnable {

    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println("In B" + i);
        }
        System.out.println("End of loop B");
    }
}
