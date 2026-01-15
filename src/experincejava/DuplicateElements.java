package experincejava;

import java.util.*;

public class DuplicateElements {
   public static void main(String[] args) {
      Stack<String> stringStack = new Stack<>();

      stringStack.push("Vishangi");
      stringStack.push("Pratik");
      stringStack.push("Pedhavi");

      String p = stringStack.peek();


      System.out.println(p);
   }

}
