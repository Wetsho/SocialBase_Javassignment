public class User {
    private int id;
    private final String username;
    private final String email;
    private final String password;
    private final int cellphone;
    private final String fullname;

    public User(String username, String email, String password, int cellphone, String fullname ) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.cellphone = cellphone;
        this.fullname = fullname;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getCellphone() {
        return cellphone;
    }

    public String getFullname() {
        return fullname;
    }
}

