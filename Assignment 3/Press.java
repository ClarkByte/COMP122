import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A class for modelling printing of book objects.
 * 
 * @author Matthew Clark
 */
public class Press {
    
    //attributes
    private Map<String, List<Book>> shelf;
    private int shelfSize;
    private Map<String, Integer> edition;
    private String bookDir;
    
    //constructors
    /**
     * Constructor to set size of shelf and directory location book info is stored at.
     * @param pathToBookDir - Directory name for accessing books
     * @param sSize - Size of shelf for object
     */
    public Press(String pathToBookDir, int sSize) {
        shelfSize = sSize;
        bookDir = pathToBookDir;
        shelf = new HashMap<String,List<Book>>();
        edition = new HashMap<String, Integer>();
        //for loop checking all files in directory
        //find file names of the .txt files and add to shelf and edition
        //to shelf add bookID (name of .txt file) with empty list
        //to edition add bookID (name of .txt file) with 0
        File dir = new File(pathToBookDir);
        File[] dirList = dir.listFiles();
        if (dirList != null && dir.isDirectory()) { //check directory contains files and is actually a directory
            String fn;
            String bookID;
            for(int i = 0; i < dirList.length; i++) {
                fn = (dirList[i].toString()).substring(pathToBookDir.length() + 1); //remove dir from front
                bookID  = fn.substring(0,(fn.length() - 4)); //remove .txt from end
                shelf.put(bookID, new ArrayList<Book>());
                edition.put(bookID, 0);
            }
        }
    }


    //methods
    /**
     * Method for getting a list of bookIDs and returning them.
     * @return List of bookID strings.
     */
    public List<String> getCatalogue() {
        List<String> catalogue = new ArrayList<String>();
        for (String bookID : shelf.keySet()) {
            catalogue.add(bookID);
        }
        return catalogue;
    }

    /**
     * Method for printing a book.
     * Method gets title, author and content of the book from the file associated with bookID.
     * @param bookID - ID number of book to print.
     * @param editionNum - Edition number of book to print.
     * @return Book object based on data in file associated with bookID.
     * @throws IOException - if file doesn't exist or data inside file doesn't fit pattern.
     */
    public Book print(String bookID, int editionNum) throws IOException{
        if (edition.get(bookID) == null) {
            throw new IllegalArgumentException("BookID not in press");
        }
        try {
            String fName = bookDir + "/" + bookID + ".txt";
            File bFile = new File(fName);
            String fContent = Files.readString(bFile.toPath());
            Pattern t = Pattern.compile("Title: .*");
            Pattern a = Pattern.compile("Author: .*");
            Pattern c = Pattern.compile("\\*\\*\\* .*");
            Matcher tMatch = t.matcher(fContent);
            Matcher aMatch = a.matcher(fContent);
            Matcher cMatch = c.matcher(fContent);
            
            tMatch.find();
            String title = fContent.substring(tMatch.start() + 7,tMatch.end());
            aMatch.find();
            String author = fContent.substring(aMatch.start() + 8,aMatch.end());
            cMatch.find();
            String content = fContent.substring(cMatch.end()+2);
            Book book = new Book(title, author, content, editionNum);
            return book;
        } catch (IllegalStateException e) {
            throw new IOException("Invalid format inside file");
        } catch (IOException e) {
            throw e;
        }
    }

    /**
     * Method to request an amount of a book from the press.
     * If there is not enough on the shelf, more will be printed to fulfill order and refill shelf.
     * @param bookID - book being requested.
     * @param amount - how many books wanted.
     * @return List of book objects.
     */
    public List<Book> request(String bookID, int amount) {
        if (edition.get(bookID) == null) {
            throw new IllegalArgumentException("BookID not in press");
        }
        List<Book> booksOutput = new ArrayList<Book>();
        try {
            List<Book> booksOnShelf = shelf.get(bookID);
            while ((amount > 0)&&(booksOnShelf.size() > 0)) {//loop while until shelf is empty or you have enough books
                booksOutput.add(booksOnShelf.get(0));
                booksOnShelf.remove(0);
            }
            if (amount > 0) { //if shelf has become empty
                edition.put(bookID, edition.get(bookID)+1);
                Book bookToPrint = print(bookID, edition.get(bookID));
                while (amount > 0) {
                    booksOutput.add(bookToPrint);
                }
                for (int i =0; i < shelfSize; i++) {
                    booksOnShelf.add(bookToPrint);
                }
                shelf.put(bookID, booksOnShelf);
            }
        } catch (IOException e) {
            booksOutput = new ArrayList<Book>();
            return booksOutput;
        }
        return booksOutput;
    }

}
