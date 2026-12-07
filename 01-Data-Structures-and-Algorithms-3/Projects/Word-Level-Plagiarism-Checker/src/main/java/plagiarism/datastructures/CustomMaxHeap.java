package plagiarism.datastructures;

import java.util.Comparator;
import java.util.NoSuchElementException;

// A binary max-heap built on a plain array. We use this to rank corpus
// sources by similarity without sorting the whole list - inserting and
// extracting the top result are both O(log n), which matters when the
// corpus is large.
public class CustomMaxHeap<T> {

    private Object[] elements;
    private int size;
    private Comparator<T> comparator;

    public CustomMaxHeap(int capacity, Comparator<T> comparator) {
        if (capacity < 1) capacity = 1;
        this.elements = new Object[capacity];
        this.comparator = comparator;
        this.size = 0;
    }

    public void insert(T item) {
        if (size == elements.length) {
            growArray();
        }
        elements[size] = item;
        bubbleUp(size);
        size++;
    }

    @SuppressWarnings("unchecked")
    public T extractMax() {
        if (size == 0) {
            throw new NoSuchElementException("Heap is empty");
        }
        T max = (T) elements[0];
        size--;
        elements[0] = elements[size];
        elements[size] = null;
        bubbleDown(0);
        return max;
    }

    // Moves a newly inserted element up until the heap property
    // (parent >= children) is restored.
    @SuppressWarnings("unchecked")
    private void bubbleUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (comparator.compare((T) elements[index], (T) elements[parentIndex]) > 0) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    // Moves the new root down until the heap property is restored.
    @SuppressWarnings("unchecked")
    private void bubbleDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            if (left < size && comparator.compare((T) elements[left], (T) elements[largest]) > 0) {
                largest = left;
            }
            if (right < size && comparator.compare((T) elements[right], (T) elements[largest]) > 0) {
                largest = right;
            }
            if (largest == index) break;

            swap(index, largest);
            index = largest;
        }
    }

    private void swap(int i, int j) {
        Object temp = elements[i];
        elements[i] = elements[j];
        elements[j] = temp;
    }

    private void growArray() {
        Object[] bigger = new Object[elements.length * 2];
        System.arraycopy(elements, 0, bigger, 0, elements.length);
        elements = bigger;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}