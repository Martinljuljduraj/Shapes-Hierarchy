// ShapeCollection - Array of shapes
public class ShapeCollection
{
   // data
   private Shape[] shapeList;
   
   // constructor 
   public ShapeCollection()
   {
      shapeList = new Shape[4];
      shapeList[0] = new Circle(10.0);
      shapeList[1] = new Rectangle(5.0, 3.0, 5.0, 3.0);
      shapeList[2] = new Circle(5.0);
      shapeList[3] = new Parallelogram(10.0, 4.0, 10.0, 4.0, 5.0);
   }
   
   // areaAndPerimeter method
   public void areaAndPerimeter()
   {
      for(int i = 0; i < shapeList.length; i++)
      {
         System.out.println(shapeList[i]);
         System.out.println("Area = " + shapeList[i].area());
         System.out.println("Perimeter = " + shapeList[i].perimeter());
         System.out.println("------------------------------------------");
      }
   }
}