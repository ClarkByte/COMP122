/**
 * A class for modelling a book containing attributes like title, author, content and edition.
 * 
 * @author Matthew Clark
 */
public class Book {

    //attributes
    private String title;
    private String author;
    private String content;
    private int edition;

    //constructors
    /**
     * Constructs Book object with attributes.
     * @param t - title attribute
     * @param a - author attribute
     * @param c - content attribute
     * @param e - edition attribute
     */
    public Book(String t, String a, String c, int e) {
        title = t;
        author = a;
        content = c;
        edition = e;
    }


    //methods
    /**
     * Simple get method for the title attribute.
     * @return title attribute
     */
    public String getTitle() {
        return title;
    }

    /**
     * Simple get method for author attribute.
     * @return author attribute
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Simple get method for the content attribute.
     * @return content attribute
     */
    public String getContent() {
        return content;
    }

    /**
     * Simple get method for the edition attribute.
     * @return edition attribute
     */
    public int getEdition() {
        return edition;
    }

    /**
     * Method that returns the number of pages in the book.
     * This is calculated by dividing the number of characters in the book by 700 and rounding up.
     * @return pages - the number of pages.
     */
    public int getPages() {
        String c = getContent();
        int p = (int) Math.ceil((double) c.length() / 700);
        return p;
    }

    /**
     * An overloaded toString method.
     * @return Book's title, author and edition as a string.
     */
    public String toString() {
        String s = "Title: " + getTitle() + "\nAuthor: " + getAuthor() + "\nEdition: " + getEdition();
        return s;
    }
    
}
