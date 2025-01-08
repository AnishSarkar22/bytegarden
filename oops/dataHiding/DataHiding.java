// Demonstrate data hiding/encapsulation in Java by creating a Rectangle class with private fields (length, breadth) and public methods (getters/setters) to access these fields. Also, add methods to calculate area, perimeter, and to check if it is a square.
package oops.dataHiding;

class Rectangle
{
    private double length;
    private double breadth;
    
    public double getLength() // getter method (read value)
    {
        return length;
    }
    
    public double getBreadth() // getter method (read value)
    {
        return breadth;
    }
    
    public void setLength(double l) // setter method (write value)
    {
        if(l>=0)
            length=l;
        else
            length=0;
    }
    
    public void setBreadth(double b) // setter method (write value)
    {
        if(b>=0)
            breadth=b;
        else 
            breadth=0;
    }
    
    public double area() 
    {
        //return length*breadth;
        return getLength()*getBreadth();
    }
    
    public double perimeter()
    {
        return 2*(length+breadth);
    }
    
    public boolean isSquare()
    {
        if(length==breadth)
            return true;
        else 
            return false;
    }
}
        

public class DataHiding {

    public static void main(String[] args) {
        Rectangle r=new Rectangle();
        r.setLength(10.5);//check with negative values.
        r.setBreadth(5.5);
        
        System.out.println("Area "+r.area());
        System.out.println("Perimeter "+r.perimeter());
        System.out.println("Is Square "+r.isSquare());
        
        System.out.println("Length "+r.getLength());
        System.out.println("Breadth "+r.getBreadth());
    }
    
}