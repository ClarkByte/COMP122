/**
 * A subclass of Substitution containing methods for encrypting/decrypting text using a Vigenere cipher and a given key.
 * 
 * @author Matthew Clark
 */
public class Vigenere extends Substitution {

    //attributes
    private Cipher[] ciphers;
    private int position = 0;

    
    //constructors
    /**
     * Default constructor which sets position to 0 and initialises ciphers to contain 1 identity Caesar object.
     */
    public Vigenere() {
        ciphers = new Cipher[1];
        ciphers[1] = new Caesar();
        position = 0;
    }

    /**
     * Constructor which sets position to 0 and intitialises ciphers to have Caesar objects with shift values based on each letter of the given key.
     * @param key - key to create ciphers with for future encryption/decryption using this Vigenere object
     */
    public Vigenere(String key) {
        ciphers = new Cipher[key.length()];
        char c;
        int shift;
        for (int i = 0; i < key.length(); i++) {
            c = key.charAt(i);
            if ((c >= 'a')&&(c <= 'z')) { //lowercase
                shift = c - 'a';
                ciphers[i] = new Caesar(shift);
            } else if ((c >= 'A')&&(c <= 'Z')) { //uppercase
                shift = c - 'A';
                ciphers[i] = new Caesar(shift);
            } else { //not in the alphabet
                ciphers[i] = new Caesar();
            }
        }
        position = 0;
    }


    //methods
    /**
     * Method for incrementing the position value.
     * Increments value and resets it to 0 if it has becomes larger than ciphers.length.
     */
    private void incPos() {
        position++;
        if (position == ciphers.length) {
            position = 0;
        }
    }

    /**
     * Method which encrypts an individual character.
     * @param c - the character to encrypt
     * @return - the encrypted character
     */
    public char encrypt(char c) {
        String encS = ciphers[position].encrypt(Character.toString(c));
        char encC = encS.charAt(0);
        incPos();
        return encC;
    }

    /**
     * Method which decrypts an individual character.
     * @param c - the character to decrypt
     * @return - the decrypted character
     */
    public char decrypt(char c) {
        String decS = ciphers[position].decrypt(Character.toString(c));
        char decC = decS.charAt(0);
        incPos();
        return decC;
    }
    
    /**
     * The main method to encrypt or decrypt when this class is called from the command line.
     * @param args - command line arguments, encrypt/decrypt, key, cipher text
     */
    public static void main (String[] args) {
        String usageErr = "Usage: java Vigenere encrypt key \"cipher text\"";
        if (args.length < 3) {
            System.out.println("Too few parameters!");
            System.out.println(usageErr);
        } else if (args.length > 3) {
            System.out.println("Too many parameters!");
            System.out.println(usageErr);
        }
        else { //correct number of parameters
            String request = args[0];
            String key = args[1];
            String text = args[2];
            Vigenere bob = new Vigenere(key);
            if (request.equals("encrypt")) {
                System.out.println(bob.encrypt(text));
            } else if (request.equals("decrypt")) {
                System.out.println(bob.decrypt(text));
            } else {
                System.out.println("First parameter must be \"encrypt\" or \"decrypt\"!");
                System.out.println(usageErr);
            }
        }
    }
}
