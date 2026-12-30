import javax.swing.*;

/** Only the admin can open this form. */
public class UserForm extends FormPanel<User> {
    private final User current;
    private final JTextField username = new JTextField(15);
    private final JPasswordField password = new JPasswordField(15);
    private final RadioGroup<Role> role = new RadioGroup<>(Role.values());

    UserForm(User current) {
        super("User Accounts", DataStore.users, "U", "ID", "Username", "Role");
        this.current = current;
        addField("Username", username);
        addField("Password (blank = keep)", password);
        addField("Role", role);
        refresh();
    }

    @Override
    User readForm(String id) {
        String name = required(username, "Username");
        if (DataStore.users.stream().anyMatch(u -> u.username.equals(name) && !u.getId().equals(id))) {
            throw new IllegalArgumentException("That username is already used.");
        }
        String secret = new String(password.getPassword());
        User old = DataStore.users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
        if (old != null && old.getId().equals(current.getId()) && role.getValue() != Role.ADMIN) {
            throw new IllegalArgumentException("You cannot remove your own admin role.");
        }
        if (old != null && secret.isEmpty()) {
            return new User(old, name, role.getValue());
        }
        if (secret.length() < 6) {
            throw new IllegalArgumentException("Password needs at least 6 characters.");
        }
        return new User(id, name, secret, role.getValue());
    }

    @Override
    void beforeDelete(User u) {
        if (u.getId().equals(current.getId())) {
            throw new IllegalArgumentException("You cannot delete your own account.");
        }
    }

    @Override
    void fillForm(User u) {
        username.setText(u.username);
        password.setText("");
        role.setValue(u.role);
    }

    @Override
    void clearForm() {
        username.setText("");
        password.setText("");
        role.setValue(Role.RECEPTIONIST);
    }
}
