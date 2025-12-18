import java.util.Scanner;

class CircularArray {
    private int[] arr;
    private int size;
    private int front;
    private int rear;
    private int count;

    public CircularArray(int size) {
        this.size = size;
        arr = new int[size];
        front = 0;
        rear = -1;
        count = 0;
    }

    // Check for duplicate
    private boolean isDuplicate(int value) {
        for (int i = 0; i < count; i++) {
            int index = (front + i) % size;
            if (arr[index] == value) return true;
        }
        return false;
    }

    // Add element
    public void add(int value) {
        if (count == size) {
            System.out.println("Array is full. Cannot add element.");
            return;
        }
        if (isDuplicate(value)) {
            System.out.println("Duplicate element! Cannot add.");
            return;
        }
        rear = (rear + 1) % size;
        arr[rear] = value;
        count++;
        System.out.println(value + " added successfully.");
    }

    // Remove element
    public void remove() {
        if (count == 0) {
            System.out.println("Array is empty. Cannot remove element.");
            return;
        }
        int removed = arr[front];
        front = (front + 1) % size;
        count--;
        System.out.println(removed + " removed successfully.");
    }

    // Display elements
    public void display() {
        if (count == 0) {
            System.out.println("Array is empty.");
            return;
        }
        System.out.print("Elements: ");
        for (int i = 0; i < count; i++) {
            int index = (front + i) % size;
            System.out.print(arr[index] + " ");
        }
        System.out.println();
    }

    // Search element
    public void search(int value) {
        for (int i = 0; i < count; i++) {
            int index = (front + i) % size;
            if (arr[index] == value) {
                System.out.println(value + " found at position " + (i+1));
                return;
            }
        }
        System.out.println(value + " not found.");
    }
}

class CircularArrayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the circular array: ");
        int size = sc.nextInt();

        CircularArray ca = new CircularArray(size);

        while (true) {
            System.out.println("\n1. Add Element");
            System.out.println("2. Remove Element");
            System.out.println("3. Display Elements");
            System.out.println("4. Search Element");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter element to add: ");
                    int valueToAdd = sc.nextInt();
                    ca.add(valueToAdd);
                    break;
                case 2:
                    ca.remove();
                    break;
                case 3:
                    ca.display();
                    break;
                case 4:
                    System.out.print("Enter element to search: ");
                    int valueToSearch = sc.nextInt();
                    ca.search(valueToSearch);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}