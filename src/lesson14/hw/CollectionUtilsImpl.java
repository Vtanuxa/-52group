package lesson14.hw;

import java.util.*;

public class CollectionUtilsImpl implements CollectionUtils {
    @Override
    public Collection<Integer> union(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }
        Collection<Integer> union = new ArrayList<>();
        union.addAll(a);
        union.addAll(b);
        return union;
    }

    @Override
    public Collection<Integer> intersection(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }
        Collection<Integer> result = new ArrayList<>();
        for (Integer num : a) {
            if (b.contains(num)) {
                result.add(num);
            }
        }
        for (Integer num : b) {
            if (a.contains(num)) {
                result.add(num);
            }
        }
        return result;
    }

    @Override
    public Set<Integer> unionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }
        Set<Integer> result = new HashSet<>();
        result.addAll(a);
        result.addAll(b);
        return result;
    }

    @Override
    public Set<Integer> intersectionWithoutDuplicate(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }
        Set<Integer> result = new HashSet<>();
        for (Integer num : a) {
            if (b.contains(num)) {
                result.add(num);
            }
        }
        for (Integer num : b) {
            if (a.contains(num)) {
                result.add(num);
            }
        }
        return result;
    }

    @Override
    public Collection<Integer> difference(Collection<Integer> a, Collection<Integer> b) throws NullPointerException {
        if (a == null || b == null) {
            throw new NullPointerException();
        }
        Collection<Integer> result = new ArrayList<>();
        for (Integer number : a) {
            if (!b.contains(number)) {
                result.add(number);
            }
        }
        for (Integer number : b) {
            if (!a.contains(number)) {
                result.add(number);
            }
        }
        return result;
    }
}