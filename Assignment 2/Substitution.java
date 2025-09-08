/**
 * An abstract superclass for subclasses with different variations of substitution based decryption/encryption.
 * 
 * @author Matthew Clark
 */
public abstract class Substitution implements Cipher {
    
    /**
     * Method for single character encryption to be defined by subclasses.
     * 
     * @param c - character to encrypt
     * @return encrypted character
     */
    public abstract char encrypt(char c);
    
    /**
     * Method for single character decryption to be defined by subclasses.
     * 
     * @param c - character to decrypt
     * @return decrypted character
     */
    public abstract char decrypt(char c);


    /**
     * Method for encrypting a String one character at a time.
     * 
     * Method signature taken from the interface.
     * @param plaintext - plaintext string to encrypt
     * @return ciphertext - encrypted version of the plaintext string
     */
    public String encrypt(String plaintext) {
        String ciphertext = "";
        for (int i = 0; i < plaintext.length(); i++) {
            char c = plaintext.charAt(i);
            ciphertext = ciphertext + encrypt(c);
        }
        return ciphertext;
    }

    /**
     * Method for decrypting a String one character at a time.
     * 
     * Method signature taken from the interface.
     * @param ciphertext - ciphertext string to decrypt
     * @return plaintext - decrypted version of the ciphertext string
     */
    public String decrypt(String ciphertext) {
        String plaintext = "";
        for (int i = 0; i < ciphertext.length(); i++) {
            char c = ciphertext.charAt(i);
            plaintext = plaintext + decrypt(c);
        }
        return plaintext;
    }

}
