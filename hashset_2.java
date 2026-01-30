
import java.util.HashSet;

public class hashset_2 {
    public static void main(String[] args) {
        HashSet<Integer> surya = new HashSet<>();
        surya.add(1);
        surya.add(1); // hashset includes only unique elements
        surya.add(1);
        // System.out.println(surya);
        for (int i : surya) {
            System.out.println(i);
        }
    }
}
