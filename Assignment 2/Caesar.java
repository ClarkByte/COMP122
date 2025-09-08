/**
 * A subclass of MonoAlphaSubstitution specifically for Caesar-Cipher shifting.
 * 
 * @author Matthew Clark
 */
public class Caesar extends MonoAlphaSubstitution {

    //attributes
    private int shift = 0;

    //constructors
    /**
     * Default constructor method which sets shift and mapping to default 0 or empty values.
     */
    public Caesar() {
        shift = 0;
        mapping = "";
    }

    /**
     * Constructor method which sets shift based on value in parameter (changes value so shift is between 0-26) and sets mapping via call to caesarMapping().
     * @param s - shift value for the Caesar object
     */
    public Caesar(int s) {
        shift = s%26;
        mapping = caesarMapping();
    }


    //methods

    /**
     * A method which creates a mapping string in the style inputted to MonoAlphaSubstitution.
     * @return - CaesarShift style mapping string
     */
    private String caesarMapping() {
        String map = "";
        char c;
        char shiftC;
        int tempShift;
        for (int i = 0; i<26; i++) { //lowercase
            tempShift = (i+shift)%26;
            c = (char) ('a'+i);
            shiftC = (char) ('a'+tempShift);
            map = map + c + shiftC;
        }
        for (int j = 0; j<26; j++) { //capitals
            tempShift = (j+shift)%26;
            c = (char) ('A'+j);
            shiftC = (char) ('A'+tempShift);
            map = map + c + shiftC;
        }


        return map;
    }


    /**
     * The main method to encrypt or decrypt when this class is called from the command line.
     * @param args - command line arguments, encrypt/decrypt, shift, cipher text
     */
    public static void main(String[] args) {
        String usageErr = "Usage: java Caesar encrypt n \"cipher text\"";
        if (args.length < 3) {
            System.out.println("Too few parameters!");
            System.out.println(usageErr);
        } else if (args.length > 3) {
            System.out.println("Too many parameters!");
            System.out.println(usageErr);
        }
        else { //correct number of parameters
            String request = args[0];
            int shift = Integer.parseInt(args[1]);
            String text = args[2];
            Caesar bob = new Caesar(shift);
            if (request.equals("encrypt")) {
                System.out.println(bob.encrypt(text));
            } else if (request.equals("decrypt")) {
                System.out.println(bob.decrypt(text));
            } else {
                System.out.println("The first parameter must be \"encrypt\" or \"decrypt\"!");
                System.out.println(usageErr);
            }
        }
    }
    
}
