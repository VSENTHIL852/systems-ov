// File: util/OTPGenerator.java
package util;

import java.util.Random;

public class OTPGenerator {
    
    private static final int OTP_LENGTH = 6;
    
    /**
     * Generates a random 6-digit OTP
     * @return String containing the OTP
     */
    public static String generateOTP() {
        Random random = new Random();
        StringBuilder otp = new StringBuilder();
        
        for (int i = 0; i < OTP_LENGTH; i++) {
            otp.append(random.nextInt(10));
        }
        
        return otp.toString();
    }
    
    /**
     * Validates the entered OTP against the generated OTP
     * @param generatedOTP The OTP that was generated
     * @param enteredOTP The OTP entered by user
     * @return true if OTP matches, false otherwise
     */
    public static boolean validateOTP(String generatedOTP, String enteredOTP) {
        return generatedOTP != null && generatedOTP.equals(enteredOTP);
    }
}