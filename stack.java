import java.util.Stack;

public class stack{
    public static void main(String[] args){
        Stack<String> animals = new Stack<>();
        animals.push("dog");
        animals.push("cat");
        animals.push("horse");
       // animals.pop();
        System.out.println(animals);
        System.out.println(animals.peek());
        animals.pop();
        System.out.println(animals);

        for(String ele : animals){
            System.out.println("animal are: "+ ele);
        }
    }
}