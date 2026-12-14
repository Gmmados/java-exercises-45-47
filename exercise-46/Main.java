public class Main {
    public static void main(String[] args) {
        Book firstBook = new Book("Things Fall Apart", "Chinua Achebe", 209);
        Book secondBook = new Book("The Old Man and the Sea", "Ernest Hemingway", 127);

        firstBook.displayDetails();
        System.out.println();
        secondBook.displayDetails();
    }
}
