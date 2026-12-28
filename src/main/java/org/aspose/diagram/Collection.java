package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Provides the abstract base class for a strongly typed collection.
 */
public abstract class Collection<T> implements Iterable<T> {

    // Fields
    List<T> list;

    /**
     * Default constructor.
     */
    protected Collection() {
        this.list = new ArrayList<T>();
    }

    /**
     * Constructor with capacity.
     *
     * @param capacity initial capacity
     */
    protected Collection(int capacity) {
        this.list = new ArrayList<T>(capacity);
    }

    int add(T item) {
        this.list.add(item);
        return this.list.size() - 1;
    }

    int addItem(T item) {
        return add(item);
    }

    /**
     * Adds a range of items.
     *
     * @param collection items to add
     */
    void addRange(Iterable<T> collection) {
        for (T t : collection) {
            this.list.add(t);
        }
    }

    public int binarySearch(T item) {
        return Collections.binarySearch(this.list, item, NaturalComparer.<T>get());
    }

    /** Natural-order comparator. */
    private static class NaturalComparer<U> implements Comparator<U> {
        private static final NaturalComparer INSTANCE = new NaturalComparer();

        @SuppressWarnings("unchecked")
        public static <U> NaturalComparer<U> get() {
            return (NaturalComparer<U>) INSTANCE;
        }

        @SuppressWarnings("unchecked")
        public int compare(U o1, U o2) {
            return ((Comparable<U>) o1).compareTo(o2);
        }
    }

    public int binarySearch(T item, Comparator<T> comparer) {
        return Collections.binarySearch(this.list, item, comparer);
    }

    public int binarySearch(int index, int count, T item, Comparator<T> comparer) {
        List<T> sub = this.list.subList(index, index + count);
        return Collections.binarySearch(sub, item, comparer);
    }

    public boolean contains(T item) {
        return this.list.contains(item);
    }

    /**
     * Converts all elements using the supplied converter.
     *
     * @param <TOutput> output type
     * @param converter conversion function
     * @return list of converted items
     */
    <TOutput> List<TOutput> convertAll(Function<T, TOutput> converter) {
        List<TOutput> result = new ArrayList<TOutput>(this.list.size());
        for (T t : this.list) {
            result.add(converter.apply(t));
        }
        return result;
    }

    public void copyTo(T[] array) {
        this.list.toArray(array);
    }

    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return this.list.size() == 0;
    }

    public void copyTo(T[] array, int arrayIndex) {
        System.arraycopy(this.list.toArray(), 0, array, arrayIndex, this.list.size());
    }

    public void copyTo(int index, T[] array, int arrayIndex, int count) {
        for (int i = 0; i < count; i++) {
            array[arrayIndex + i] = this.list.get(index + i);
        }
    }

    public boolean exists(Predicate<T> match) {
        for (T t : this.list) {
            if (match.test(t)) {
                return true;
            }
        }
        return false;
    }

    boolean isExist(int index) {
        return (index >= 0 && index < this.list.size());
    }

    public T find(Predicate<T> match) {
        for (T t : this.list) {
            if (match.test(t)) {
                return t;
            }
        }
        return null;
    }

    public List<T> findAll(Predicate<T> match) {
        List<T> result = new ArrayList<T>();
        for (T t : this.list) {
            if (match.test(t)) {
                result.add(t);
            }
        }
        return result;
    }

    public int findIndex(Predicate<T> match) {
        return findIndex(0, this.list.size(), match);
    }

    public int findIndex(int startIndex, Predicate<T> match) {
        return findIndex(startIndex, this.list.size() - startIndex, match);
    }

    public int findIndex(int startIndex, int count, Predicate<T> match) {
        int end = Math.min(startIndex + count, this.list.size());
        for (int i = startIndex; i < end; i++) {
            if (match.test(this.list.get(i))) {
                return i;
            }
        }
        return -1;
    }

    public T findLast(Predicate<T> match) {
        for (int i = this.list.size() - 1; i >= 0; i--) {
            T t = this.list.get(i);
            if (match.test(t)) {
                return t;
            }
        }
        return null;
    }

    public int findLastIndex(Predicate<T> match) {
        return findLastIndex(this.list.size() - 1, this.list.size(), match);
    }

    public int findLastIndex(int startIndex, Predicate<T> match) {
        return findLastIndex(startIndex, startIndex + 1, match);
    }

    public int findLastIndex(int startIndex, int count, Predicate<T> match) {
        int end = Math.max(startIndex - count + 1, 0);
        for (int i = startIndex; i >= end; i--) {
            if (match.test(this.list.get(i))) {
                return i;
            }
        }
        return -1;
    }

    List<T> getRange(int index, int count) {
        return new ArrayList<T>(this.list.subList(index, index + count));
    }

    public int indexOf(T item) {
        return this.list.indexOf(item);
    }

    public int indexOf(T item, int index) {
        for (int i = index; i < this.list.size(); i++) {
            if (this.list.get(i).equals(item)) {
                return i;
            }
        }
        return -1;
    }

    public int indexOf(T item, int index, int count) {
        int end = Math.min(index + count, this.list.size());
        for (int i = index; i < end; i++) {
            if (this.list.get(i).equals(item)) {
                return i;
            }
        }
        return -1;
    }

    void insert(int index, T item) {
        this.list.add(index, item);
    }

    public int lastIndexOf(T item) {
        return this.list.lastIndexOf(item);
    }

    public int lastIndexOf(T item, int index) {
        for (int i = index; i >= 0; i--) {
            if (this.list.get(i).equals(item)) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndexOf(T item, int index, int count) {
        int end = Math.min(index + count, this.list.size());
        for (int i = index; i < end; i++) {
            if (this.list.get(i).equals(item)) {
                return i;
            }
        }
        return -1;
    }

    void remove(T item) {
        this.list.remove(item);
    }

    int removeAll(Predicate<T> match) {
        int original = this.list.size();
        this.list.removeIf(match::test);
        return original - this.list.size();
    }

    void removeRange(int index, int count) {
        for (int i = 0; i < count; i++) {
            this.list.remove(index);
        }
    }

    void reverse() {
        Collections.reverse(this.list);
    }

    void reverse(int index, int count) {
        List<T> sub = this.list.subList(index, index + count);
        Collections.reverse(sub);
    }

    void sort() {
        Collections.sort(this.list, NaturalComparer.<T>get());
    }

    void sort(Comparator<T> comparer) {
        Collections.sort(this.list, comparer);
    }

    void sort(int index, int count, Comparator<T> comparer) {
        List<T> sub = this.list.subList(index, index + count);
        Collections.sort(sub, comparer);
    }

    /**
     * An enumerator over the elements in the collection.
     *
     * @return an enumerator over the elements in the collection.
     */
    public Iterator<T> getEnumerator() {
        return this.list.iterator();
    }

    @Override
    public Iterator<T> iterator() {
        return this.list.iterator();
    }

    int size() {
        return this.list.size();
    }

    /**
     * Remove all elements.
     */
    public void clear() {
        onClear();
        this.list.clear();
        onClearComplete();
    }

    /**
     * Returns an enumerator for all elements.
     */
    Iterator<T> iEnumerableGetEnumerator() {
        return this.list.iterator();
    }

    /**
     * Removes the element at the specified index.
     *
     * @param index the zero-based index
     */
    public void removeAt(int index) {
        this.list.remove(index);
    }

    /**
     * Copies the entire list to a compatible one-dimensional System.Array, starting at the specified index of the target array.
     */
    void iCollectionCopyTo(Object[] array, int index) {
        for (Object obj : array) {
            array[index++] = obj;
        }
    }

    /**
     * Insert an element to the list at the specific position.
     */
    void insertObject(int index, Object value) {
        this.list.add(index, (T) value);
    }

    
    /**
     * Gets or sets the number of elements that the list can contain.
     *
     * @return the number of elements that the list can contain.
     */
    public int getCapacity() {
        return this.list.size();
    }

    /**
     * Sets the number of elements that the list can contain.
     *
     * @param capacity the new number of elements that the list can contain.
     */
    public void setCapacity(int capacity) {
        if (this.list instanceof ArrayList) {
            ((ArrayList<T>) this.list).ensureCapacity(capacity);
        }
    }

    /**
     * Gets the number of elements.
     *
     * @return the number of elements.
     */
    public int getCount() {
        return this.list.size();
    }

    protected List<T> getInnerList() {
        return this.list;
    }

    /**
     * Gets a value indicating whether access to the list is synchronized (thread safe).
     */
    boolean isSynchronized() {
        return false;
    }

    /**
     * Gets an object that can be used to synchronize access to the list.
     */
    Object getSyncRoot() {
        return null;
    }

    /**
     * Gets or sets the element at the specified index.
     *
     * @param index the zero-based index of the element
     * @return the element at the specified index
     */
    public T get(int index) {
        return this.list.get(index);
    }

    /**
     * Gets or sets the element at the specified index.
     *
     * @param index the zero-based index of the element
     * @param value the new element at the specified index
     */
    public void set(int index, T value) {
        this.list.set(index, value);
    }

    boolean isReadOnly() {
        return false;
    }

    protected void onClearComplete() {
        // Hook for subclasses.
    }

    protected void onClear() {
        // Hook for subclasses.
    }
}
