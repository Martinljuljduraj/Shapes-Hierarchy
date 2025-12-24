abstract public class Shape
{
   // data
   protected double side;
   
   // constructor 
   public Shape(double side)
   {
      this.side = side;
   }
   
   // reporter 
   public String toString()
   {
      String result;
      result = "The first side/radius is " + side + " \n";
      return result;
   }
   
   // abstract methods
   abstract public double area();// no body
   
   abstract public double perimeter();
   
}