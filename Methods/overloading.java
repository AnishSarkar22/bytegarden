// program to demonstrate method overloading
package methods;

public class Overloading {
    // this method is being compared with the other two methods
    public int max(int x, int y) {
        return (x > y) ? x : y;
    }
    
    // Different Data Types (Method for float values)
    public float max(float x, float y) {
        return (x > y) ? x : y;
    }

    // Different Number of Parameters (Method for three integers)
    public int max(int x, int y, int z) {
        return (x > y) ? ((x > z) ? x : z) : ((y > z) ? y : z);
    }
}
