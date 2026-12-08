public class CustomLinkedListTest {
    public static void main(String[] args) {
        CustomLinkedList list = new CustomLinkedList();

        System.out.println("Testing Linked List");

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("After insertion:");
        list.display();

        list.remove(1);

        System.out.println("After removal:");
        list.display();

        System.out.println("Testing invalid index:");
        list.remove(10);
        list.insert(100, 10);

        System.out.println("Testing empty list:");
        CustomLinkedList emptyList = new CustomLinkedList();
        emptyList.remove(0);
        emptyList.display();

        System.out.println("Test completed.");
    }
}
