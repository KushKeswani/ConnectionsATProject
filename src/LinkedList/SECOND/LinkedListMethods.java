package LinkedList.SECOND;

import java.util.LinkedList;
import java.util.Arrays;
import java.util.Iterator;

public class LinkedListMethods {
    // 1. return a newLL a at the end of b
    public static LinkedList<String> append(LinkedList<String> a, LinkedList<String> b) {

        LinkedList<String> ll = new LinkedList<String>();
        ll.addAll(b);
        ll.addAll(a);
        return ll;
    }

    // 2. return a newLL of alternating values
    public static LinkedList<String> alternateMerge(LinkedList<String> a, LinkedList<String> b) {
        LinkedList<String> ll = new LinkedList<String>();
        Iterator<String> itA = a.iterator();
        Iterator<String> itB = b.iterator();

        while (itA.hasNext() || itB.hasNext()) {
            if (itA.hasNext()) {
                ll.add(itA.next());
            }
            if (itB.hasNext()) {
                ll.add(itB.next());
            }
        }
        return ll;
    }

    // 3. return a newLL of reverse values
    public static LinkedList<String> reverse(LinkedList<String> staff) {
        LinkedList<String> rev = new LinkedList<String>();
        for (String s : staff) {
            rev.addFirst(s);
        }
        return rev;

    }

    // 4. return a newLL with a duplicate of each item (HTJW will become HHTTJJWW)
    public static LinkedList<String> duplicate(LinkedList<String> staff) {
        LinkedList<String> dup = new LinkedList<String>();
        for (String s : staff) {
            dup.add(s);
            dup.add(s);
        }
        return dup;
    }

    // 5. return a newLL with a repeat of the list at the end (HTJW will become
    // HTJWHTJW)
    public static LinkedList<String> repeat(LinkedList<String> staff) {
        LinkedList<String> rep = new LinkedList<String>();
        rep.addAll(staff);
        rep.addAll(staff);
        return rep;
    }

    // 6. Write a method that will search for and delete an inputted string
    public static void delete(LinkedList<String> staff, String searchFor) {
        Iterator<String> it = staff.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s.equals(searchFor)) {
                it.remove();
            }
        }

    }

    // 7. Write a method that will merge 2 LinkedLists in alphabetical order
    // precondition: both LinkedLists are in order
    public static LinkedList<String> merge(LinkedList<String> one, LinkedList<String> two) {
        LinkedList<String> merged = new LinkedList<String>();
        Iterator<String> it1 = one.iterator();
        Iterator<String> it2 = two.iterator();

        String s1 = null;
        String s2 = null;

        if (it1.hasNext()) {
            s1 = it1.next();
        }
        if (it2.hasNext()) {
            s2 = it2.next();
        }

        while (s1 != null || s2 != null) {
            if (s2 == null || (s1 != null && s1.compareTo(s2) <= 0)) {
                merged.add(s1);
                if (it1.hasNext()) {
                    s1 = it1.next();
                } else {
                    s1 = null;
                }
            } else {
                merged.add(s2);
                if (it2.hasNext()) {
                    s2 = it2.next();
                } else {
                    s2 = null;
                }
            }
        }

        return merged;
    }

    public static void main(String[] args) {
        // 1
        LinkedList<String> a = new LinkedList<>(Arrays.asList("H", "T", "J", "W"));
        LinkedList<String> b = new LinkedList<>(Arrays.asList("A", "B", "C"));
        LinkedList<String> appended = LinkedListMethods.append(a, b);
        System.out.println("1) append(a, b): " + appended);

        // 2
        LinkedList<String> alt = LinkedListMethods.alternateMerge(a, b);
        System.out.println("2) alternateMerge(a, b): " + alt);

        // 3
        LinkedList<String> rev = LinkedListMethods.reverse(a);
        System.out.println("3) reverse(a): " + rev);

        // 4
        LinkedList<String> dup = LinkedListMethods.duplicate(a);
        System.out.println("4) duplicate(a): " + dup);

        // 5
        LinkedList<String> rep = LinkedListMethods.repeat(a);
        System.out.println("5) repeat(a): " + rep);

        // 6
        LinkedList<String> staff = new LinkedList<>(Arrays.asList("H", "T", "J", "W", "T", "Z"));
        System.out.println("Before delete('T'): " + staff);
        LinkedListMethods.delete(staff, "T");
        System.out.println("After delete('T'):  " + staff);

        // 7)
        LinkedList<String> one = new LinkedList<>(Arrays.asList("Apple", "Mango", "Pear"));
        LinkedList<String> two = new LinkedList<>(Arrays.asList("Apricot", "Banana", "Peach", "Plum"));

        System.out.println("\nList one (sorted): " + one);
        System.out.println("List two (sorted): " + two);

        LinkedList<String> merged = LinkedListMethods.merge(one, two);
        System.out.println("Merged result: " + merged);

    }

}
