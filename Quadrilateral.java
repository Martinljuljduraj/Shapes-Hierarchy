public class Quadrilateral extends Shape
{
   // data
   protected double side2, side3, side4;
   
   // constructor
   public Quadrilateral(double side, double side2, double side3, double side4)
   {
      super(side);
      this.side2 = side2;
      this.side3 = side3;
      this.side4 = side4;
   }
   
   // toString
   public String toString()
   {
      String result;
      result = super.toString();
      result += "The second side is " + side2 + "\n";
      result += "The third side is " + side3 + "\n";
      result += "The fourth side is " + side4 + "\n";
      return result;
   }
   
   // area
   public double area()
   {
      return 1.0;
   }
   
   public double perimeter()
   {
      return 1.0;
   }
}