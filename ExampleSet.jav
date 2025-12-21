import java.util.*;
public class ExampleSet
{
  public static void main(String [] args)
  {
    HashSet<Integer> hs=new HashSet<Integer>();
    hs.add(10);
    hs.add(20);
    hs.add(30);
    System.out.println(hs);
    System.out.println("-------------");
    System.out.println(hs.size());
    System.out.println("-------------");
    System.out.println(hs.isEmpty());
    System.out.println("-------------");
    System.out.println(hs.clone());
    for(Object i :hs)
    {
       System.out.println(i);
    }

 }
}