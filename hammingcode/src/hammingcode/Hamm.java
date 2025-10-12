package hammingcode;
public class Hamm {

    public static void main(String[] args) {
        int[] inp = {1, 1, 0, 0, 0, 0, 1, 1, 1, 0, 0, 1};
        int[] msg = {2, 9, 9, 1, 9, 1, 0, 0, 9, 0, 0, 1, 1, 1, 0, 0, 9, 1};
        String Parity ="EVEN"; //Change to ODD or EVEN
        int msglength =msg.length;
        int nHammingBits =5;

        for (int i = 0;i < nHammingBits; i++) {
            int parityPos = (int) Math.pow(2, i); // 1, 2, 4, 8, 16
            int sum = 0;

            // Go through the message in blocks of size 2 * parityPos
            for (int j = parityPos; j < msg.length; j += 2 * parityPos) {
             
                for (int k = 0; k < parityPos && (j + k) <msg.length; k++) {
                    sum += msg[j + k];
                }
            }
            // Calculate parity bit using method
            int parityBit = calculateParity(sum, Parity);

            
            System.out.println("For "+Parity+" parity check:");
            System.out.println("Message length: " + msglength);
            System.out.println("The sum is " +sum);
            System.out.println("Parity bit h" + (i+1) +"=" + parityBit);
            System.out.println();
        }
    }

   
    public static int calculateParity(int sum, String parity) {
        int r = sum%2;

        if (parity.equalsIgnoreCase("EVEN")) {
            if (r == 0) {
                return 0;
            } else {
                return 1;
            }
        } else if (parity.equalsIgnoreCase("ODD")) {
            if (r== 0) {
                return 1;
            } else {
                return 0;
            }
        } else {
            System.out.println("Invalid parity type. Use 'EVEN' or 'ODD'.");
            return -1;
        }
    }
}
