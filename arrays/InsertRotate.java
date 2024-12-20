// program to insert an element in an array and left rotate an array
package arrays;

public class InsertRotate
{
    public static void main(String[] args) 
    {
        insertElement();
        leftRotate();
    }

    // Inserting an Element in an array
    public static void insertElement() 
    {
        int A[] = new int[10];
        A[0] = 3; A[1] = 9; A[2] = 7; A[3] = 8; A[4] = 12; A[5] = 6;
        
        int n = 6;
        
        System.out.println("Before Inserting: ");
        for(int i = 0; i < n; i++)
            System.out.print(A[i] + ",");
        System.out.println("");
     
        int x = 20;
        int index = 2;
        
        for(int i = n; i > index; i--)
            A[i] = A[i-1];
        A[index] = x;
        
        System.out.println("After Inserting: ");
        for(int i = 0; i < n + 1; i++)
            System.out.print(A[i] + ",");
        System.out.println("");
    }
    
    // Left Rotation of array
    public static void leftRotate() 
    {
        int A[] = {3, 9, 7, 8, 12, 6, 15, 5, 4, 10};
        
        System.out.println("Before Rotation: ");
        for(int x : A)
            System.out.print(x + ",");
        System.out.println("");
        
        int temp = A[0];
        
        for(int i = 1; i < A.length; i++)
        {
            A[i-1] = A[i];
        }
        A[A.length-1] = temp;
        
        System.out.println("After Rotation: ");
        for(int x : A)
            System.out.print(x + ",");
        System.out.println("");
    }
}