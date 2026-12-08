public class CustomStack{

  private Alert[] stack;
  private int top;
  private int capacity;

  public CustomStack(int capacity) {
    this.capacity = capacity;
    stack = new Alert[capacity];
    top =-1;
  }
  
// Check if stack is empty
public boolean isEmpty(){
  return top == -1;
}

// Check if stack is full
public boolean isFull(){
  return top == capacity - 1;
}

// Add an alert to the stack
public void push(Alert alert) {
  if (isFull()) {
    System.out.println("Stack is full. Cannot add alert.");
    return;
 }

top++;
        stack[top] = alert;

        System.out.println("Alert added to stack successfully.");
    }

    // Remove the top alert
    public Alert pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot remove alert.");
            return null;
        }

        Alert removedAlert = stack[top];
        stack[top] = null;
        top--;

        return removedAlert;
    }

    // View the top alert
    public Alert peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. No alert to display.");
            return null;
        }

        return stack[top];
    }

    // Display all alerts in the stack
    public void displayStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        System.out.println("\nAlerts in Stack:");

        for (int i = top; i >= 0; i--) {
            System.out.println("--------------------");
            stack[i].displayAlert();
        }
    }
}


