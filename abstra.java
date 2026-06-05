abstract class shape
{
 public abstract void draw();
 void display()
  {
   System.out.println("this is class shape ");
  }
}
class circle extends shape
{
 public void draw()
  {
   System.out.println("this is class circle ");
  }
}
public class abstra
{
 public static void main(String[] args)
 {
  shape s=new circle();
  s.display();
  s.draw();
 }
}