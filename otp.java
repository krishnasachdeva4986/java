import java.security.SecureRandom;

interface OTPGeneratorInterface {
    String generateOTP(int length);
}

abstract class AbstractOTPGenerator implements OTPGeneratorInterface {
    protected String generateRandomDigits(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("OTP length must be positive");
        }

        SecureRandom random = new SecureRandom();
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < length; i++) {
            otp.append(random.nextInt(10));
        }
        return otp.toString();
    }
}

class OTPService extends AbstractOTPGenerator {
    public String generateOTP(int length) {
        return generateRandomDigits(length);
    }
}

public class otp {
    public static void main(String[] args) {
        OTPGeneratorInterface generator = new OTPService();
        System.out.println("Generated OTP: " + generator.generateOTP(6));
    }
}