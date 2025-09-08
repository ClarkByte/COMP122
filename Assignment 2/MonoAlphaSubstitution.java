/**
 * A subclass of Substitution containing methods for encryption/decryption based on substituting characters for other characters according to a given mapping.
 * 
 * @author Matthew Clark
 */
public class MonoAlphaSubstitution extends Substitution{

    //attributes
    protected String mapping;


    //constructors
    /**
     * Default Constructor method with a blank mapping.
     */
    public MonoAlphaSubstitution() {
        mapping = "";
    }

    /**
     * Constructor method which sets mapping to the value of the given String parameter.
     * @param mapInp - mapping value for the created MonoAlphaSubstitution object
     */
    public MonoAlphaSubstitution(String mapInp) {
        mapping = mapInp;
    }



    //methods
    /**
     * Method to check if there are any repeats in mapping.
     * Repeats in mapping show that 2 or more characters map to the same character so, decryption will be inaccurate and thus not performed.
     * 
     * @return - boolean to show if there are repeats
     */
    private boolean repeatChecker() {
        boolean repeats = false;
        int i = 0;
        int j = i+2;
        while ((i<mapping.length()) && (!repeats)) {
            while ((j<mapping.length())&&(!repeats)) {
                if (mapping.charAt(i) == mapping.charAt(j)) {
                    repeats = true;
                }
                j+=2;
            }
            i+=2;
            j=i+2;
        }
        return repeats;
    }

    /**
     * Method which takes one character and encrypts it according to the mapping.
     * @param c - the character to encrypt
     * @return - encrypted character
     */
    public char encrypt(char c) {
        boolean f = false;
        int i = 0;
        char mappedC = c;

        while ((i < mapping.length())&&(!f)) {
            if (mapping.charAt(i) == c) {
                f = true;
                mappedC = mapping.charAt(i+1);
            }
            i += 2;
        }
        return mappedC;
    }

    /**
     * Method which takes one character and decrypts it according to the mapping.
     * Will only work properly if there are no repeated characters but this check will be done in main().
     * @param c - the character to decrypt
     * @return - decrypted character
     */
    public char decrypt(char c) {
        boolean f = false;
        int i = 1;
        char mappedC = c;

        while ((i < mapping.length())&&(!f)) {
            if (mapping.charAt(i) == c) {
                f = true;
                mappedC = mapping.charAt(i-1);
            }
            i += 2;
        }
        return mappedC;
    }


    /**
     * The main method to encrypt or decrypt when this class is called from the command line.
     * @param args - command line arguments, encrypt/decrypt, key, cipher text
     */
    public static void main(String[] args) {
        String usageErr = "Usage: java MonoAlphaSubstitution encrypt key \"cipher text\"";
        if (args.length < 3) {
            System.out.println("Too few parameters!");
            System.out.println(usageErr);
        } else if (args.length > 3) {
            System.out.println("Too many parameters!");
            System.out.println(usageErr);
        }
        else { //correct number of parameters
            String request = args[0];
            String map = args[1];
            String text = args[2];
            MonoAlphaSubstitution bob = new MonoAlphaSubstitution(map);
            if (request.equals("encrypt")) {
                System.out.println(bob.encrypt(text));
            } else if (request.equals("decrypt")) {
                if (!(bob.repeatChecker())) {
                    System.out.println(bob.decrypt(text));
                } else {
                    System.out.println("Cannot decrypt accurately with this mapping");
                    System.out.println(usageErr);
                }
                
            } else {
                System.out.println("The first parameter must be \"encrypt\" or \"decrypt\"!");
                System.out.println(usageErr);
            }
        }
    }
    
}
