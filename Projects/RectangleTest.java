public class RectangleTest {
    public static void main(String[] args) {
        // Create two Rectangle objects
        Rectangle rectangle1 = new Rectangle(5, 50, "yellow");
        Rectangle rectangle2 = new Rectangle(5, 50, "yellow");
        
        // Display properties of rectangle1
        System.out.println("Properties of rectangle1:");
        System.out.println("Width: " + rectangle1.getWidth());
        System.out.println("Height: " + rectangle1.getHeight());
        System.out.println("Color: " + rectangle1.getColor());
        System.out.println("Area: " + rectangle1.findArea());
        System.out.println("Perimeter: " + rectangle1.findPerimeter());

        System.out.println(); // Add a blank line for separation

        // Display properties of rectangle2
        System.out.println("Properties of rectangle2:");
        System.out.println("Width: " + rectangle2.getWidth());
        System.out.println("Height: " + rectangle2.getHeight());
        System.out.println("Color: " + rectangle2.getColor());
        System.out.println("Area: " + rectangle2.findArea());
        System.out.println("Perimeter: " + rectangle2.findPerimeter());
    }
}
