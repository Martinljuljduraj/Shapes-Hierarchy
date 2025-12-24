public class Parallelogram extends Quadrilateral
{
   // data
   private double height;
   
   // constructor 
   public Parallelogram(double side, double side2, double side3, double side4, double height)
   {
      super(side, side2, side3, side4);
      this.height = height;
   }
   
   // reporter
   public String toString()
   {
      String result;
      result = "This is a parallelogram. \n";
      result += super.toString();
      result += "The height is " + height + "\n";
      return result;
   }
   
   // area method
   public double area()
   {
      double area = side * height;
      return area;
   }
   
   // perimeter
   public double perimeter()
   {
      double perimeter = 2 * (side + side2);
      return perimeter;
   }
}