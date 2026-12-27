package mvc.controller;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class PasswordHasher {

    private static PasswordHasher instance = new PasswordHasher();

    private PasswordHasher() {}

    public static PasswordHasher getInstance() {
        return instance;
    }

    public byte[] getSHA(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return md.digest(input.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public String hashHex(String input) {
        return HexFormat.of().formatHex(getSHA(input));
    }

    public boolean verifyHash(String plainPwd, String hex) {
        if (plainPwd == null || hex == null) return false;
        byte[] actual = getSHA(plainPwd);
        byte[] excepted = HexFormat.of().parseHex(hex.trim().toLowerCase());
        return MessageDigest.isEqual(actual, excepted);
    }
}
