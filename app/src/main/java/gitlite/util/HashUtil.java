package gitlite.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public final class HashUtil {

    private HashUtil() {
        // Prevent instantiation
    }

    public static String sha1(String content) {

        try {

            MessageDigest messageDigest =
                    MessageDigest.getInstance("SHA-1");

            byte[] hashBytes =
                    messageDigest.digest(content.getBytes());

            return HexFormat.of().formatHex(hashBytes);

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException("SHA-1 algorithm not found.", e);

        }

    }

}