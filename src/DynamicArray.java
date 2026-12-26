public class DynamicArray {
    private int[] arr;
    static private int count;
    private int size;

    public DynamicArray(int count) { //Konstruktor z możliwością ustalenia pojemności tablicy
        arr = new int[count];
        size = 0;
    }
    public DynamicArray(){ //Bazowy konstruktor, z pojemnością 2
        arr = new int[2];
        size = 0;
    }

    public void resize(){
        int[] tempArray=new int[arr.length * 2]; //Tworzenie nowej tymczasowej tablicy, która jest dwa razy większa od poprzedniej
        for(int i = 0; i < size ;  i++){
            tempArray[i]=arr[i]; //Dodanie starych danych do tymczasowej tablicy
        }
        arr = tempArray; //Przypisywanie referencji do nowej tablicy
    }

}
