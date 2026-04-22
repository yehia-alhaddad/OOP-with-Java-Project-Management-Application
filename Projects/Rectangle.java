public class Rectangle {
    private double width;
    private double height;
    private static String color;
    
    public Rectangle(){
        this.width=0.0;
        this.height=0.0;
        Rectangle.color="";
    }
    public Rectangle(double width,double height,String color){
        this.width = width;
        this.height = height;
        Rectangle.color = color;
    }
    
    public void setColor(String color){
        Rectangle.color=color;
    }
    
    public void setHeight(double height){
        this.height = height;
    }
    
    public void setWidth(double width){
        this.width = width;
    }
    
    public double getHeight(){
        return height;
    }
    
    public double getWidth(){
        return width;
    }
    
    public String getColor(){
        return color;
    }
    
    public double findArea(){
        return width*height;
    }
    
    public double findPerimeter(){
        return (width*2)+(height*2);
    }
}
