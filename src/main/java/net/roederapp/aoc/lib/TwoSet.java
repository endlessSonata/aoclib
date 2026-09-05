package net.roederapp.aoc.lib;

import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class TwoSet<T> implements Set<T> {
    public final T item1;
    public final T item2;
    private final Set<T> iteratorSet;

    public TwoSet(T item1, T item2) {
        this.item1 = item1;
        this.item2 = item2;

        if(Objects.equals(item1, item2)) {
            this.iteratorSet = Set.of(item1);
        } else {
            this.iteratorSet = Set.of(item1, item2);
        }
    }

    public TwoSet(Collection<T> other) {
        assert other.size() == 2;
        Iterator<T> it = other.iterator();
        assert it.hasNext();
        item1 = it.next();
        assert it.hasNext();
        item2 = it.next();
        assert !it.hasNext();
        if(bothElementsAreEqual()) {
            this.iteratorSet = Set.of(item1);
        } else {
            this.iteratorSet = Set.of(item1, item2);
        }
    }

    public int size() {
        return 2;
    }

    public boolean isEmpty() {
        return false;
    }

    public boolean contains(Object o) {
        if (o == null) {
            return this.item1 == null || this.item2 == null;
        } else {
            return o.equals(this.item1) || o.equals(this.item2);
        }
    }

    public Iterator<T> iterator() {
        return this.iteratorSet.iterator();
    }

    public Object[] toArray() {
        return new Object[]{this.item1, this.item2};
    }

    public <T1> T1[] toArray(T1[] a) {
        if (a != null && a.length >= 2) {
            a[0] = (T1) this.item1;
            a[1] = (T1) this.item2;
            if (a.length >= 3) {
                a[2] = null;
            }

            return a;
        } else {
            return (T1[])(new Object[]{this.item1, this.item2});
        }
    }

    public boolean add(T t) {
        throw new RuntimeException("TwoSet is immutable");
    }

    public boolean remove(Object o) {
        throw new RuntimeException("TwoSet is immutable");
    }

    public boolean containsAll(Collection<?> c) {
        for(Object o : c) {
            if (o == null) {
                if (this.item1 != null || this.item2 != null) {
                    return false;
                }
            } else if (!o.equals(this.item1) || !o.equals(this.item2)) {
                return false;
            }
        }

        return true;
    }

    public boolean addAll(Collection<? extends T> c) {
        throw new RuntimeException("TwoSet is immutable");
    }

    public boolean retainAll(Collection<?> c) {
        throw new RuntimeException("TwoSet is immutable");
    }

    public boolean removeAll(Collection<?> c) {
        throw new RuntimeException("TwoSet is immutable");
    }

    public void clear() {
        throw new RuntimeException("TwoSet is immutable");
    }

    public boolean bothElementsAreEqual() {
        if(this.item1 == null) {
            return this.item2 == null;
        } else if (this.item2 == null) {
            return false;
        }
        return item1.equals(item2);
    }

    public boolean equals(Object o) {
        return o == this || this.iteratorSet.equals(o);
    }

    public int hashCode() {
        return (this.item1 == null ? 0 : this.item1.hashCode()) + (this.item2 == null ? 0 : this.item2.hashCode());
    }
}
