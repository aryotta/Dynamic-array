public class DynamicArray {
    private int[] arr;
    static private int count;

    public DynamicArray(int count) {
        arr = new int[count];
    } //Konstruktor z możliwością ustalenia pojemności tablicy
    public DynamicArray(){arr = new int[2]}; //Bazowy konstruktor, z pojemnością 2

    public void resize(){
        int[] tempArray=new int[arr.length * 2]; //Tworzenie nowej tymczasowej tablicy, która jest dwa razy większa od poprzedniej
        for(int i = 0; i < count ;  i++){
            tempArray[i]=arr[i]; //Dodanie starych danych do tymczasowej tablicy
        }
        arr = tempArray; //Przypisywanie referencji do nowej tablicy
    }

}
