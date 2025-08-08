package Array;

public class ArrayPrinter {

  // TIME: O(n)
  // SPACE: O(1)
  public static <T> void print(MyDynamicArray<T> array) {
    for (int i = 0; i < array.getSize(); i++)
      System.out.println(i + ": " + array.get(i));
  }

}
