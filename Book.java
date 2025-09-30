public class Book {
    String title;
    String[] authors;

       public Book(String title, String... authors) {
        this.title = title;
        this.authors = authors;
    }

    public void showDetails() {
        System.out.println("Title: " + title.toUpperCase());

        if (title.contains("Java")) {
            System.out.println("This book is about Java.");
        }

        System.out.println("Authors:");
        for (String author : authors) {
            System.out.println("- " + author.trim());
        }

        System.out.println();
    }

    public static void main(String[] args) {
        Book b1 = new Book("  Java Basics  ", "chetan", "Shailaja mam");
        Book b2 = new Book("Dbms", "Shristry mam");

        b1.showDetails();
        b2.showDetails();
    }
}
