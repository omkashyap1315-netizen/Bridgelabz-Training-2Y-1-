package Queue.CaseBasedProblem;

class Book {
    int bookId;
    String title;
    String author;

    Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " by " + author;
    }
}

class BookNode {
    Book data;
    BookNode next;

    BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

class HistoryNode {
    Book data;
    HistoryNode prev, next;

    HistoryNode(Book data) {
        this.data = data;
    }
}

class StackNode {
    Book data;
    StackNode next;

    StackNode(Book data) {
        this.data = data;
    }
}

class StudentNode {
    String name;
    StudentNode next;

    StudentNode(String name) {
        this.name = name;
    }
}

class Catalog {

    public BookNode removeDuplicates(BookNode head) {
        BookNode curr = head;
        while (curr != null && curr.next != null) {
            if (curr.data.bookId == curr.next.data.bookId) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
        return head;
    }

    public int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) return 0;
        int count = head.data.title.toLowerCase().contains(query.toLowerCase()) ? 1 : 0;
        return count + searchByTitleRecursive(head.next, query);
    }

    public void display(BookNode head) {
        if (head == null) {
            System.out.println("  (empty)");
            return;
        }
        for (BookNode t = head; t != null; t = t.next)
            System.out.println("  " + t.data);
    }
}

class BrowsingHistory {
    private HistoryNode head, tail;

    public void addHistory(Book book) {
        HistoryNode node = new HistoryNode(book);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    public boolean removeHistory(int bookId) {
        HistoryNode curr = head;
        while (curr != null) {
            if (curr.data.bookId == bookId) {
                if (curr.prev != null) curr.prev.next = curr.next;
                else head = curr.next;

                if (curr.next != null) curr.next.prev = curr.prev;
                else tail = curr.prev;
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public void displayForward() {
        System.out.println("History (oldest -> newest):");
        if (head == null) System.out.println("  (empty)");
        for (HistoryNode t = head; t != null; t = t.next)
            System.out.println("  " + t.data);
    }

    public void displayBackward() {
        System.out.println("History (newest -> oldest):");
        if (tail == null) System.out.println("  (empty)");
        for (HistoryNode t = tail; t != null; t = t.prev)
            System.out.println("  " + t.data);
    }
}

class ReturnDropBox {
    private StackNode top;

    public void returnBook(Book book) {
        StackNode node = new StackNode(book);
        node.next = top;
        top = node;
        System.out.println("Returned to drop-box: " + book);
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty.");
            return null;
        }
        Book b = top.data;
        top = top.next;
        System.out.println("Processed & shelved: " + b);
        return b;
    }

    public Book peekTopReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty.");
            return null;
        }
        return top.data;
    }
}

class ReservationWaitlist {
    private StudentNode front, rear;

    public void joinWaitlist(String studentName) {
        StudentNode node = new StudentNode(studentName);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        System.out.println(studentName + " joined the waitlist.");
    }

    public String allocateBook() {
        if (front == null) {
            System.out.println("Waitlist is empty.");
            return null;
        }
        String name = front.name;
        front = front.next;
        if (front == null) rear = null;
        System.out.println("Book allocated to: " + name);
        return name;
    }

    public void displayWaitlist() {
        System.out.println("Waitlist (first -> last):");
        if (front == null) System.out.println("  (empty)");
        int pos = 1;
        for (StudentNode t = front; t != null; t = t.next)
            System.out.println("  " + pos++ + ". " + t.name);
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("===== TASK 1: Remove Duplicates (Sorted SLL) =====");
        Catalog catalog = new Catalog();
        BookNode head = new BookNode(new Book(101, "Data Structures in Java", "Goodrich"));
        head.next = new BookNode(new Book(101, "Data Structures in Java", "Goodrich"));
        head.next.next = new BookNode(new Book(102, "Java: The Complete Reference", "Schildt"));
        head.next.next.next = new BookNode(new Book(103, "Algorithms", "Sedgewick"));
        head.next.next.next.next = new BookNode(new Book(103, "Algorithms", "Sedgewick"));
        head.next.next.next.next.next = new BookNode(new Book(104, "Clean Code", "Martin"));

        System.out.println("Before:");
        catalog.display(head);
        head = catalog.removeDuplicates(head);
        System.out.println("After:");
        catalog.display(head);

        System.out.println("\n===== TASK 2: Recursive Search =====");
        String query = "JAVA";
        int matches = catalog.searchByTitleRecursive(head, query);
        System.out.println("Matches for \"" + query + "\": " + matches);

        System.out.println("\n===== TASK 3: Browsing History (DLL) =====");
        BrowsingHistory history = new BrowsingHistory();
        history.addHistory(new Book(101, "Data Structures in Java", "Goodrich"));
        history.addHistory(new Book(102, "Java: The Complete Reference", "Schildt"));
        history.addHistory(new Book(103, "Algorithms", "Sedgewick"));
        history.displayForward();
        history.displayBackward();
        System.out.println("Remove id 102: " + history.removeHistory(102));
        System.out.println("Remove id 999: " + history.removeHistory(999));
        history.displayForward();

        System.out.println("\n===== TASK 4: Return Drop-Box (Stack) =====");
        ReturnDropBox dropBox = new ReturnDropBox();
        dropBox.returnBook(new Book(201, "Operating Systems", "Silberschatz"));
        dropBox.returnBook(new Book(202, "Computer Networks", "Tanenbaum"));
        dropBox.returnBook(new Book(203, "Database Systems", "Korth"));
        System.out.println("Top of drop-box: " + dropBox.peekTopReturn());
        dropBox.processReturn();
        dropBox.processReturn();
        System.out.println("Top of drop-box: " + dropBox.peekTopReturn());

        System.out.println("\n===== TASK 5: Reservation Waitlist (Queue) =====");
        ReservationWaitlist waitlist = new ReservationWaitlist();
        waitlist.joinWaitlist("Shivi");
        waitlist.joinWaitlist("Rahul");
        waitlist.joinWaitlist("Priya");
        waitlist.displayWaitlist();
        waitlist.allocateBook();
        waitlist.displayWaitlist();
    }
}