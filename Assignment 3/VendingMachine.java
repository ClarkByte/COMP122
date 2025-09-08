import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.lang.IllegalArgumentException;

/**
 * A class to model a vending machine selling book objects.
 * 
 * @author Matthew Clark
 */
public class VendingMachine {

    //atributes
    private List<Book> shelf;
    private double locationFactor;
    private double cassette;
    private double safe;
    private String password;


    //constructors
    /**
     * Constructor for the Vending Machine Object.
     * @param lf - location factor attribute.
     * @param p - Password attribute.
     */
    public VendingMachine(double lf, String p) {
        locationFactor = lf;
        password = p;
        cassette = 0;
        safe = 0;
        shelf = new ArrayList<Book>();
    }


    //methods
    /**
     * Simple get method for the Cassette attribute.
     * @return cassette atribute value.
     */
    public double getCassette() {
        return cassette;
    }

    /**
     * Method for inserting a coin to the machine.
     * Checks parameter value fits that of a valid coin then adds it to cassette if valid.
     * @param coin - coin being inputted.
     * @throws IllegalArgumentException - If coin inputted is not a valid coin this exception is thrown.
     */
    public void insertCoin(double coin) throws IllegalArgumentException{
        //check coin is valid
        Double[] validCoins = {0.01, 0.02, 0.05, 0.1, 0.2, 0.5, 1.0, 2.0};
        Boolean valid = false;
        int i = 0;
        while ((!valid)&&(i < validCoins.length)) {
            if (validCoins[i] == coin) {
                valid = true;
            }
            i++;
        }
        if (!valid) {
            throw new IllegalArgumentException("Invalid Coin");
        } else {
            //coin is valid
            cassette += coin;
        }
    }

    /**
     * Method which returns the value of the cassette and resets it 0.
     * @return value stored in cassette attribute.
     */
    public double returnCoins() {
        double x = getCassette();
        cassette = 0;
        return x;
    }

    /**
     * Method which restocks the shelf with a list of book objects if the inputted password is correct.
     * Throws an InvalidPasswordException is password parameter doesn't match object's password attribute.
     * @param books - List of book objects to put on shelf.
     * @param password - password to compare to password attribute.
     */
    public void restock(List<Book> books, String password){
        if (checkPassword(password)) {
            //password is correct
            shelf.addAll(books);
        } else {
            throw new InvalidPasswordException("Invalid Password");
        }
    }

    /**
     * Method which returns the value of the safe and resets it to 0 if the inputted password is correct.
     * Throws an InvalidPasswordException is password parameter doesn't match object's password attribute.
     * @param password - password to compare to password attribute.
     * @return value stored in the safe.
     */
    public double emptySafe(String password) {
        if (checkPassword(password)) {
            //password is correct
            double x = safe;
            safe = 0;
            return x;
        } else {
            throw new InvalidPasswordException("Invalid Password");
        }
    }

    /**
     * Method which returns the toString() method of every book on the shelf as a List of Strings.
     * @return List containing information about each book
     */
    public List<String> getCatalogue() {
        List<String> catalogue = new ArrayList<String>();
        Iterator<Book> iter = shelf.iterator();
        while (iter.hasNext()) {
            Book b = iter.next();
            catalogue.add(b.toString());
        }
        return catalogue;
    } 

    /**
     * Method which returns the price of a book.
     * Price of a book is found by multiplying the number of pages by the location factor of the vending machine object.
     * @param index Index on shelf pointing to a certain book.
     * @return Price of the book.
     */
    public double getPrice(int index) {
        try {
            Book b = shelf.get(index);
            double p = locationFactor * (b.getPages());
            return p;
        } catch(IndexOutOfBoundsException e) {
            throw e;
        }
    }

    /**
     * Method which purchases a book from the vending machine object's shelf.
     * Book purchase is only possible if cassette contains enough money.
     * If purchase happens, book is removed from shelf, safe has book's value added to it and removed from cassette.
     * @param index - index of book on shelf to buy.
     * @return - Book being bought.
     */
    public Book buyBook(int index) {
        Book b = shelf.get(index);
        try {
            double price = getPrice(index);
            if (price > getCassette()) {
                throw new CassetteException("Not enough money inserted for purchase");
            } else {
                cassette = cassette - price;
                safe += price;
                shelf.remove(index);
                return b;
            }
        } catch (IndexOutOfBoundsException e) {
            throw e;
        }
    }


    /**
     * Method to perform a password check.
     * @param p - password to compare to password attribute.
     * @return true if password matches, false otherwise.
     */
    private boolean checkPassword(String p){
        if (p.equals(password)) {
            return true;
        }
        else {
            return false;
        }
    }
}

