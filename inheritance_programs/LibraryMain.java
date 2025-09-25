class Book {
    String title;
    int publicationYear;

    Book(String title, int publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
    }
    void displayInfo() {
        System.out.println("Title: " + title + ", Year: " + publicationYear);
    }
}

class Author extends Book {
    String authorName, bio;

    Author(String title, int year, String authorName, String bio) {
        super(title, year);
        this.authorName = authorName;
        this.bio = bio;
    }
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Author: " + authorName + ", Bio: " + bio);
    }
}

public class LibraryMain {
    public static void main(String[] args) {
        Author a = new Author("Java Basics", 2023, "James Gosling", "Father of Java");
        a.displayInfo();
    }
}
