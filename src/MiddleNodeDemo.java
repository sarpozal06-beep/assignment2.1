public class MiddleNodeDemo {
    public static void main(String[] args) {
        System.out.println("=== Find Middle Node Demo ===");
        System.out.println();

        SinglyLinkedList list1 = new SinglyLinkedList();
        for (int value : new int[]{1, 2, 3, 4, 5}) list1.add(value);
        System.out.println("List 1:");
        list1.display();
        System.out.println("Middle Node: " + list1.findMiddle().data);
        System.out.println();

        SinglyLinkedList list2 = new SinglyLinkedList();
        for (int value : new int[]{10, 20, 30, 40, 50, 60}) list2.add(value);
        System.out.println("List 2:");
        list2.display();
        System.out.println("Middle Node: " + list2.findMiddle().data);
        System.out.println();
    }
}
