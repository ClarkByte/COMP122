/** 
 * A way to encrypt text using the caeser cipher.
 * @author Matt Clark
 * @version 1.0
 */
public class Caesar {
    
     /** 
     * Runs the caeser cipher on a string by given shift amount given in command-line arguments.
     * First runs a check that the amount of arguments given is correct then does the encryption.
     * Encrypted version is printed out to the user.
     * @param args 2 command line arguments. 1 is amount to shift by, 2 is string to encrypt.
     */
    public static void main(String[] args) {
        //main method
        if (args.length == 2) {
            int shift = Integer.parseInt(args[0]);
            String plainText = args[1];
            String cipherText = rotate(shift, plainText);
            System.out.println(cipherText);
        }
        else if (args.length < 2) {
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
        }
        else {
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Caesar n \"cipher text\"");
        }
    }

     /** 
     * Shifts 1 individual character in the alphabet by an integer amount.
     * First checks it's part of the alphabet (not a special character or number).
     * Then shifts it using its ascii representation.
     * @param shift amount to shift character by.
     * @param c character to shift.
     * @return caeser-shifted character.
     */
    public static char rotate(int shift, char c) {
        //rotate 1 character
        char newC;
        int ascii = (int) c;
        while (shift > 25) {
            shift = shift - 26;
        }
        while (shift < 0) {
            shift += 26;
        }
        
        if ((ascii <= 90)&&(ascii >= 65)) { //capital letters
            ascii += shift;
            if (ascii > 90) {
                ascii = ascii - 26;
            }
            newC = (char) ascii;
        } 
        else if ((ascii <= 122)&&(ascii >= 97)) { //lowercase letters
            ascii += shift;
            if (ascii > 122) {
                ascii = ascii - 26;
            }
            newC = (char) ascii;
        }
        else { //a non-aphabet character
            newC = c;
        }
        
        return newC;
    }

     /** 
     * Shifts all characters in a string by an integer amount.
     * Does this by looping through each character and running rotate for individual characters.
     * @param shift amount to shift string by.
     * @param s string to encrypt.
     * @return caeser-shifted string.
     */
    public static String rotate(int shift, String s) {
        //rotate a whole string
        String newS = "";

        for (int i=0; i < s.length(); i++) {
            char newC = rotate(shift, s.charAt(i));
            newS = newS + newC;
        }
        return newS;
    }
}
