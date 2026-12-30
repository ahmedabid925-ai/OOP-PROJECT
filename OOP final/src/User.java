import java.security.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** A login account. Only a salted hash of the password is stored. */
public class User extends Record {
    private static final long serialVersionUID = 1L;

    final String username;
    final Role role;
    private final byte[] salt;
    private final byte[] hash;

    User(String id, String username, String password, Role role) {
        super(id);
        this.username = username;
        this.role = role;
        salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        hash = hash(password);
    }

    /** Copy of a user with a new name or role but the same password. */
    User(User old, String username, Role role) {
        super(old.id);
        this.username = username;
        this.role = role;
        salt = old.salt;
        hash = old.hash;
    }

    boolean matches(String password) {
        return MessageDigest.isEqual(hash, hash(password));
    }

    private byte[] hash(String password) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, 600_000, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public Object[] toRow() {
        return new Object[] {id, username, role};
    }
}
