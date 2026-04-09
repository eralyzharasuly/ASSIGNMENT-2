import java.util.ArrayList;

public class Main {
    public static void main(String arqs[]) {
        MyArrayList<Integer> array1 = new MyArrayList();
        array1.add(123);
        array1.add(3);
        array1.add(63);
        array1.add(1000);
        for ( int element: array1){
            System.out.println(element);
        }
        System.out.println();

        array1.set(2, 1111);
        for ( int element: array1){
            System.out.println(element);
        }
        System.out.println();

        array1.addFirst(555);
        array1.addLast(222);
        for ( int element: array1){
            System.out.println(element);
        }
        System.out.println();

        System.out.println(array1.getFirst());
        System.out.println(array1.getLast());
        System.out.println();

        array1.remove(2);
        array1.removeFirst();
        array1.removeLast();
        array1.sort();
        for ( int element: array1){
            System.out.println(element);
        }
        System.out.println();



        MyLinkedList<Integer> array2 = new MyLinkedList<>();
        array2.add(27);
        array2.add(12);
        array2.add(18);
        array2.addFirst(100);
        array2.addLast(1000);
        for (int element: array2){
            System.out.println(element);
        }
        System.out.println();

        array2.set(2,300);
        array2.add(3,1001);
        for (int element: array2){
            System.out.println(element);
        }
        System.out.println();

        array2.remove(2);
        array2.removeFirst();
        array2.removeLast();
        for (int element: array2){
            System.out.println(element);
        }
        System.out.println();

        array2.sort();
        for (int element: array2){
            System.out.println(element);
        }
        System.out.println();

    }
}
