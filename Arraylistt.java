import java.util.*;
public class Arraylistt{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
       // System.out.println("Array elements are: " + list);
        List<Integer> name = new ArrayList<>();
        name.add(100);
        name.add(200);
        name.add(300);

        list.addAll(name);
       // System.out.println("total array elements: "+ list);
       // list.remove(5);
        list.add(4,500);
       // System.out.println(list);

      /* for(Integer ele : list){
            System.out.println(ele);
        } */

      /*   for(int i=0; i<list.size(); i++){
            System.out.print("Element is: " +" "+ list.get(i));
        } */

        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }    
    }
}