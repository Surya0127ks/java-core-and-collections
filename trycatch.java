
import java.util.Scanner;

public class trycatch {

    Scanner inp = new Scanner(System.in);

    public static void main(String[] args) {
        trycatch ob = new trycatch();
        ob.Dividebyzero();
        ob.arryoutofrange();

    }

    void arryoutofrange() {
        int arr[] = new int[5];
        System.out.println("Enter  5 array elements:---");
        try {
            for (int i = 0; i < 6; i++) {
                arr[i] = inp.nextInt();
            }
        } catch (IndexOutOfBoundsException e) {
            System.out.println("oops... your enetered 6 elements, Array out of index..");
        }
    }

    void Dividebyzero() {
        int num1, num2, num;

        try {
            System.out.println("Enter first no.--");
            num1 = inp.nextInt();
            System.out.println("Enter second no.--");
            num2 = inp.nextInt();
            num = num1 / num2;
            System.out.println("division is:" + num);
        } catch (ArithmeticException e) {
            System.out.println("Sorry---You cant divide the no. by 0");
            System.out.println(e);
        }
    }

}
