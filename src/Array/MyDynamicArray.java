package Array;

import java.util.HashSet;
import java.util.Set;

public class MyDynamicArray<T> {

  private T[] items = (T[]) new Object[1];
  private int size;

  // TIME: O(n)
  // SPACE: O(n)
  public void insert(T item) {
    if (isFull())
      resizeArray();

    items[size++] = item;
  }

  // TIME: O(n)
  // SPACE: O(1)
  public T removeAt(int index) {
    if (isEmpty())
      return null;

    if (isInvalidIndex(index))
      throw new IllegalArgumentException("Index out of bounds");

    T deletedItem = items[index];
    for (int i = index; i < size - 1; i++)
      items[i] = items[i + 1];

    items[--size] = null;

    return deletedItem;
  }

  // TIME: 0(1)
  // SPACE: O(1)
  public T get(int index) {
    if (isInvalidIndex(index))
      return null;

    return items[index];
  }

  // TIME: O(n)
  // SPACE: O(1)
  public int indexOf(T item) {
    if (isEmpty())
      return -1;

    for (int i = 0; i < size; i++)
     if (items[i] == item)
       return i;

    return -1;
  }

  // TIME: O(1)
  // SPACE: O(1)
  public int getSize() {
    return size;
  }

  // TIME: O(n + m) where
  //   n = size of 'a'
  //   m = size of 'b'
  // SPACE: O(n + k) where
  //   n = size of 'a' stored in the HashSet 'seen'
  //   k = size of the 'duplicates' array
  public MyDynamicArray<T> intersect(MyDynamicArray<T> a, MyDynamicArray<T> b) {
    var duplicates = new MyDynamicArray<T>();
    if (a.isEmpty() || b.isEmpty())
      return duplicates;

    Set<T> seen = new HashSet<>();
    for (int i = 0; i < a.size; i++)
      seen.add(a.get(i));

    Set<T> added = new HashSet<>();
    for (int i = 0; i < b.size; i++) {
      var currentItem = b.get(i);
      if (seen.contains(currentItem) && !added.contains(currentItem)) {
        duplicates.insert(currentItem);
        added.add(currentItem);
      }
    }

    return duplicates;
  }

  // TIME: O(n)
  // SPACE: 0(1)
  public void reverse() {
    if (isEmpty())
      return;

    var left = 0;
    var right = size - 1;
    while (right > left) {
      var temp = items[left];
      items[left++] = items[right];
      items[right--] = temp;
    }
  }

  // TIME: O(n)
  // SPACE: O(1)
  public void insertAt(T item, int index) {
    if (isInvalidIndex(index))
      throw new IllegalArgumentException("Index out of bounds");

    if (isFull())
      resizeArray();

    for (int i = size - 1; i >= index; i--)
      items[i + 1] = items[i];

    items[index] = item;
    size++;
  }

  private void resizeArray() {
    T[] newItems = (T[]) new Object[items.length * 2];
    for (int i = 0; i < items.length; i++)
      newItems[i] = items[i];

    items = newItems;
  }

  private boolean isFull() {
    return size == items.length;
  }

  private boolean isEmpty() {
    return size == 0;
  }

  private boolean isInvalidIndex(int index) {
    return index < 0 || index >= size;
  }

}
