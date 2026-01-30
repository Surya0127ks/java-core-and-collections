
import java.util.HashMap;
import java.util.Scanner;

public class hashmap_1 {

   public static void main(String[]args) {
    Scanner ob1= new Scanner(System.in);
    Surya ob=new Surya();
      HashMap < Integer,String>var1 = new HashMap<>();
      var1.put(1, "Suryakant ");
      var1.put(2, "Surya");
      var1.put(3, "Suryak ");
      var1.put(4, "Sur");
    //   System.out.println(var1.get(1));
    //   System.out.println(var1);
      for(int i=1 ; i<=var1.size();i++)
      {
System.out.println(i+" "+var1.get(i));
      }
      System.out.println("enter key and data of 5 user ");
    //   int key;
    //   String data;
      for(int j=1;j<6;j++)
      {
        int key=ob1.nextInt();
        String data=ob1.next();
        ob.userdata(key, data);
      }
    //   System.out.println(ob.hashCode());
}


}
//dynamic way to take input from key and value from user 
 class Surya
{
 public void userdata(int key,String data)
 {
   HashMap <Integer,String> surya =new HashMap<>();
   surya.put(key,data);
   System.out.println(surya);
 }
}