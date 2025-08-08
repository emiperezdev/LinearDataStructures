package Array;

public class Main {

  public static void main(String[] args) {
    var array = new MyDynamicArray<Integer>();
    array.insert(10);
    array.insert(20);
    array.insert(30);
    array.insert(40);
    array.insert(50);
    array.insert(60);
    array.insertAt(55, 5);

//    var deleteItem = array.removeAt(1);

    ArrayPrinter.print(array);
//    System.out.println(">>> Deleted item: " + deleteItem);
    System.out.println(">>> Index of: " + array.indexOf(50));
    System.out.println(">>> Size: " + array.getSize());
    System.out.println(">>> Get: " + array.get(1));

    System.out.println(">>> Reverse: ");
    array.reverse();
    ArrayPrinter.print(array);

    var array1 = new MyDynamicArray<Integer>();
    array1.insert(10);
    array1.insert(20);
    array1.insert(30);

    var array2 = new MyDynamicArray<Integer>();
    array2.insert(30);
    array2.insert(20);
    array2.insert(30);

    var duplicates = array1.intersect(array1, array2);
    System.out.println(">>> Intersects: ");
    ArrayPrinter.print(duplicates);
  }

}
