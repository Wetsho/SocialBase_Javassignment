import java.sql.*;
import java.util.ArrayList;

@SuppressWarnings("ALL")
public class PostController {

    public ArrayList<Post> getAllPosts() {
        ArrayList<Post> posts = new ArrayList<>();
        String sql = "SELECT * FROM Posts";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Post post = new Post(rs.getInt("user_id"), rs.getString("content"));
                post.setId(rs.getInt("post_id"));
                posts.add(post);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return posts;
    }

    public ArrayList<Post> getPostsBySpecificUser(int userId) {
        ArrayList<Post> userPosts = new ArrayList<>();
        String sql = "SELECT * FROM Posts WHERE user_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Post post = new Post(rs.getInt("user_id"), rs.getString("content"));
                post.setId(rs.getInt("post_id"));
                userPosts.add(post);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userPosts;
    }

    public boolean createPost(Post post) {
        String sql = "INSERT INTO `jdbc`.`posts` (`user_id`, `content`) VALUES(?,?);";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, post.getUserId());
            stmt.setString(2, post.getContent());
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean createComment(Comment comment) {
        String sql = "INSERT INTO `jdbc`.`comments` (`post_id`, `user_id`, `content`) VALUES (?,?,?);";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, comment.getPostId());
            stmt.setInt(2, comment.getUserId());
            stmt.setString(3, comment.getContent());
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Comment> getCommentsByPostId(int postId) {
        ArrayList<Comment> comments = new ArrayList<>();
        String sql = "SELECT * FROM Comments WHERE post_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, postId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Comment comment = new Comment(rs.getInt("post_id"), rs.getInt("user_id"), rs.getString("content"));
                comment.setId(rs.getInt("comment_id"));
                comments.add(comment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return comments;
    }

    public boolean createReply(Reply reply) {
        String sql = "INSERT INTO `jdbc`.`reply` (`comment_id`, `user_id`, `content`) VALUES (?,?,?);";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, reply.getCommentId());
            stmt.setInt(2, reply.getUserId());
            stmt.setString(3, reply.getContent());
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public ArrayList<Reply> getRepliesByCommentId(int commentId) {
        ArrayList<Reply> replies = new ArrayList<>();
        String sql = "SELECT * FROM Reply WHERE comment_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, commentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Reply reply = new Reply(rs.getInt("comment_id"), rs.getInt("user_id"), rs.getString("content"));
                replies.add(reply);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return replies;
    }

    public int countRepliesForComment(int commentId) {
        String sql = "SELECT COUNT(*) AS total FROM reply WHERE comment_id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, commentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
