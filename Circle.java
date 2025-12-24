// Circle class - child of Shape
public class Circle extends Shape
{
   // no new data
   
   // constructor
   public Circle(double radius)
   {
      super(radius);// call constructor of parent
   }
   
   // reporter
   public String toString()
   {
      String result;
      result = "This is a circle. \n";
      result += super.toString();
      return result;
   }
   
   // area method
   public double area()
   {
      double area = Math.PI * Math.pow(side, 2);
      return area;
   }
   
   // perimeter method
   public double perimeter()
   {
      double perimeter = 2 * Math.PI * side;
      return perimeter;
   }
}