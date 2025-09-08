 /** 
 * A way to decode caeser-cipher encrypted text.
 * @author Matt Clark
 * @version 1.0
 */
public class Brutus {
    public static final double[] english = {
        0.0855, 0.0160, 0.0316, 0.0387, 0.1210, 0.0218, 0.0209, 0.0496, 0.0733,
        0.0022, 0.0081, 0.0421, 0.0253, 0.0717, 0.0747, 0.0207, 0.0010, 0.0633,
        0.0673, 0.0894, 0.0268, 0.0106, 0.0183, 0.0019, 0.0172, 0.0011
    };

     /** 
     * Returns an array of the amount of times each letter is present in a string.
     * Does this by looping through the string character by character and adding 1 to an array for that character.
     * @param s is string passed to the method where we want a letter count.
     * @return integer array with number of occurrences of each letter of the alphabet within the string.
     */
    public static int[] count(String s) {
        int[] letters = new int[26];
        char c;
        int pos;
        s = s.toLowerCase();

        for (int i = 0; i < s.length(); i++) {
            c = s.charAt(i);
            pos = c- 'a';
            if ((pos >=0)&&(pos <26)) { //check it's in the alphabet (not special char or number)
                letters[pos]++;
            }
        }

        return letters;
    }

     /** 
     * Returns an array of the frequency with which each letter of the alphabet is present in a string.
     * Does this by calling count() and then dividing each integer value by total number of letters in the string.
     * @param s is string passed to the method where we want a frequency count.
     * @return integer array with frequency of each letter of the alphabet in the string.
     */
    public static double[] frequency(String s) {
        double[] freqs = new double[26];
        int[] count = count(s);
        int letterNum = 0;

        for (int i=0; i<count.length; i++) { //count number of letters in string rather than just characters
            letterNum += count[i];
        }

        for (int j=0; j<freqs.length; j++) { //divide every letter count by total letter count
            freqs[j] = (double) count[j] / letterNum;
        }

        return freqs;
    }

     /** 
     * Calculates the Chi-squared score between 2 sets of frequency values.
     * Does this by performing the chi-squared summation through use of a for loop.
     * @param freq1 frequency we want to test.
     * @param freq2 frequency to compare freq1 to. Will be the english array in this case.
     * @return chiSquared value to show how similar the frequencies are.
     */
    public static double chiSquared(double[] freq1, double[] freq2) {
        double chi = 0;
        double x;
        
        for (int i=0; i< freq1.length; i++) {
            x = ((freq1[i]-freq2[i])*(freq1[i]-freq2[i]))/freq2[i];
            chi += x;
        }

        return chi;
    }

     /** 
     * Deciphers caeser-encrypted string.
     * Does this by shifting string to all 26 possible combinations and seeing which is closest to english.
     * @param args command line arguments. Will have 1 being the string to decipher.
     */
    public static void main(String[] args) {
        //main method
        if (args.length == 1) {
            double lowestChi = 100000;
            double freqComp;
            String encrypted = args[0];
            String testString;
            double[] testFreq = new double[26];
            int correctShift = 0;

            for (int i=0; i<26; i++) { //get array of all chiSquared values
                testString = Caesar.rotate(i, encrypted);
                testFreq = frequency(testString);
                freqComp = chiSquared(testFreq, english);
                if (freqComp < lowestChi) {
                    lowestChi = freqComp; //makes lowestChi the lowest comparison by the end
                    correctShift = i; //makes correctShift the index of lowestChi comparison shift
                }
            }
            System.out.println(Caesar.rotate(correctShift, encrypted));
        }
        else if (args.length == 0) {
            System.out.println("Too few parameters!");
            System.out.println("Usage: java Brutus \"cipher text\"");
        }
        else {
            System.out.println("Too many parameters!");
            System.out.println("Usage: java Brutus \"cipher text\"");
        }

    }

}