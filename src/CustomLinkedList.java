import java.util.ArrayList;
import java.util.Collections;

public class CustomLinkedList{

  private Node head;

    private class Node{
      String event;
      String date;
      Node next;

      Node(String event, String date){
          this.event = event;
          this.date = date;
          this.next = null;
      }
}
