public class Rectangle extends Quadrilateral
{
   // no new data
   
   // constructor
   public Rectangle(double side, double side2, double side3, double side4)
   {
      super(side, side2, side3, side4);
   }
   
   // reporter
   public String toString()
   {
      String result;
      result = "This is a rectangle. \n";
      result += super.toString();
      return result;
   }
   
   // area 
   public double area()
   {
      double area = side * side2;
      return area;
   }
   
   // perimeter
   public double perimeter()
   {
      double perimeter = 2 * (side + side2);
      return perimeter;
   }
}