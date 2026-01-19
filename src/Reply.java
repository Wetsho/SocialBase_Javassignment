public class Reply {
    private int id;
    private final int commentId;
    private final int userId;
    private final String content;

    public Reply(int commentId, int userId, String content) {
        this.commentId = commentId;
        this.userId = userId;
        this.content = content;
    }

    public int getCommentId() {
        return commentId;
    }

    public int getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}

