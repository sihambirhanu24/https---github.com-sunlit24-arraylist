import java.util.*;

public class ArrayList1 {

    public static void main(String[] args) {
        List<Integer> lin = new ArrayList<Integer>();

        lin.add(20);
         lin.add(30);
         lin.add(40);
         lin.add(2 , 60);   
        Iterator<Integer> iter = lin.iterator();

        while (iter.hasNext()) {
            System.out.println(iter.next());

            
        }
    System.out.println(lin);
    }

}
