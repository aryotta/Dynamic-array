public class DynamicArray {
    private int[] arr;
    static private int count;

    public DynamicArray(int count) {
        arr = new int[count];
    }
    
    public void print() 
    {
        for (int i = 0; i < arr.length; i++)
            {
                System.out.println(arr[i] + " ");
            }
        System.out.println();
    }
}
