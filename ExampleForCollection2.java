
import java.util.ArrayList;
import java.util.List;

public class ExampleForCollection2 {

	public static void main(String[] args) {
List<Integer> l = new ArrayList<>();
l.add(10);
l.add(20);
l.add(30);
l.add(40);
for(Object i : l)
{
System.out.println(i);
}
System.out.println(l.size());
System.out.println(l.contains(10));
System.out.println(l.get(1));
System.out.println(l.getLast());
System.out.println(l.getFirst());

System.out.println("-----------------------");
ArrayList<Integer> a = new ArrayList<>();
a.add(10);
a.add(25);
a.add(30);
a.add(70);
System.out.println("ArrayList"  +a);

	}

}
