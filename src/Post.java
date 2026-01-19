public class Post {
    private int id;
    private final int userId;
    private final String content;

    public Post(int userId, String content) {
        this.userId = userId;
        this.content = content;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }

}

