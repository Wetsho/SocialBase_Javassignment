import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;

public class SocialBaseGUI {
    private final UserController userController = new UserController();
    private final PostController postController = new PostController();
    private User loggedInUser;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SocialBaseGUI::new);
    }

    public SocialBaseGUI() {
        UIManager.put("Button.background", Color.DARK_GRAY);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Panel.background", Color.BLACK);
        UIManager.put("Label.foreground", Color.WHITE);
        UIManager.put("TextField.background", Color.GRAY);
        UIManager.put("TextField.foreground", Color.WHITE);
        UIManager.put("PasswordField.background", Color.GRAY);
        UIManager.put("PasswordField.foreground", Color.WHITE);
        UIManager.put("TextArea.background", Color.GRAY);
        UIManager.put("TextArea.foreground", Color.WHITE);
        UIManager.put("ScrollPane.background", Color.BLACK);
        UIManager.put("ScrollPane.foreground", Color.WHITE);

        showLoginScreen();
    }

    public void showLoginScreen() {
        JFrame frame = createFrame("SocialBase Login", 600, 600);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = createGBC();

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(20);
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(20);
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        panel.add(userLabel, gbc);
        gbc.gridy++;
        panel.add(userField, gbc);
        gbc.gridy++;
        panel.add(passLabel, gbc);
        gbc.gridy++;
        panel.add(passField, gbc);
        gbc.gridy++;
        panel.add(loginButton, gbc);
        gbc.gridy++;
        panel.add(registerButton, gbc);

        frame.add(panel);
        frame.setVisible(true);

        loginButton.addActionListener(_ -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            loggedInUser = userController.loginUser(username, password);
            if (loggedInUser != null) {
                frame.dispose();
                showMainMenu();
            } else {
                JOptionPane.showMessageDialog(frame, "Login failed!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        registerButton.addActionListener(_ -> {
            frame.dispose();
            showRegistrationScreen();
        });
    }

    public void showRegistrationScreen() {
        JFrame frame = createFrame("Register", 600, 600);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = createGBC();

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        userField.setPreferredSize(new Dimension(200, 30)); // Set preferred width and height for the text field
        JLabel fullnameLabel = new JLabel("Fullname:");
        JTextField fullnameField = new JTextField();
        fullnameField.setPreferredSize(new Dimension(200, 30));
        JLabel cellphoneLabel = new JLabel("Cellphone:");
        JTextField cellphoneField = new JTextField();
        cellphoneField.setPreferredSize(new Dimension(200, 30));
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();
        emailField.setPreferredSize(new Dimension(200, 30));
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        passField.setPreferredSize(new Dimension(200, 30));
        JButton registerButton = new JButton("Register");

        panel.add(userLabel, gbc);
        gbc.gridy++;
        panel.add(userField, gbc);
        gbc.gridy++;
        panel.add(fullnameLabel, gbc);
        gbc.gridy++;
        panel.add(fullnameField, gbc);
        gbc.gridy++;
        panel.add(cellphoneLabel, gbc);
        gbc.gridy++;
        panel.add(cellphoneField, gbc);
        gbc.gridy++;
        panel.add(emailLabel, gbc);
        gbc.gridy++;
        panel.add(emailField, gbc);
        gbc.gridy++;
        panel.add(passLabel, gbc);
        gbc.gridy++;
        panel.add(passField, gbc);
        gbc.gridy++;
        panel.add(registerButton, gbc);

        frame.add(panel);
        frame.setVisible(true);

        registerButton.addActionListener(_ -> {
            try {
                String username = userField.getText();
                String fullname = fullnameField.getText();
                int cellphone = Integer.parseInt(cellphoneField.getText());
                String email = emailField.getText();
                String password = new String(passField.getPassword());

                User newUser = new User(username, email, password, cellphone, fullname);
                if (userController.registerUser(newUser)) {
                    JOptionPane.showMessageDialog(frame, "Registration successful!");
                    frame.dispose();
                    showLoginScreen();
                } else {
                    JOptionPane.showMessageDialog(frame, "Registration failed!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid cellphone number!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void showMainMenu() {
        JFrame frame = createFrame("SocialBase Main Menu", 600, 600);

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        JButton createPostButton = new JButton("Create Post");
        JButton viewPostsButton = new JButton("View All Posts");
        JButton logoutButton = new JButton("Logout");

        panel.add(createPostButton);
        panel.add(viewPostsButton);
        panel.add(logoutButton);

        frame.add(panel);
        frame.setVisible(true);

        createPostButton.addActionListener(_ -> showCreatePostScreen());
        viewPostsButton.addActionListener(_ -> viewAllPosts());
        logoutButton.addActionListener(_ -> {
            frame.dispose();
            showLoginScreen();
        });
    }

    public void showCreatePostScreen() {
        JFrame frame = createFrame("Create Post", 600, 600);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = createGBC();

        JLabel postLabel = new JLabel("Enter Post Content:");
        JTextArea postField = new JTextArea(5, 20);
        JButton postButton = new JButton("Post");

        panel.add(postLabel, gbc);
        gbc.gridy++;
        panel.add(new JScrollPane(postField), gbc);
        gbc.gridy++;
        panel.add(postButton, gbc);

        frame.add(panel);
        frame.setVisible(true);

        postButton.addActionListener(_ -> {
            String content = postField.getText();
            Post post = new Post(loggedInUser.getId(), content);
            if (postController.createPost(post)) {
                JOptionPane.showMessageDialog(frame, "Post created!");
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(frame, "Failed to create post!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void viewAllPosts() {
        JFrame frame = createFrame("All Posts", 600, 600);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(mainPanel);

        ArrayList<Post> posts = postController.getAllPosts();

        for (Post post : posts) {
            JPanel postPanel = new JPanel();
            postPanel.setLayout(new BoxLayout(postPanel, BoxLayout.Y_AXIS));
            postPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
            postPanel.setBackground(Color.DARK_GRAY);

            JLabel postLabel = new JLabel();
            postLabel.setText("<html><b>Post:</b> " + post.getContent() + "</html>");
            postLabel.setForeground(Color.WHITE);
            postPanel.add(postLabel);
            User postAuthor = userController.getUser(post.getUserId());
            final String[][][][] username = {{{{(postAuthor != null) ? postAuthor.getUsername() : "Unknown User"}}}};

            postLabel.setText("<html><b>User:</b> " + username[0][0][0][0] + "<br><b>Post:</b> " + post.getContent() + "</html>");
            postLabel.setForeground(Color.WHITE);

            postPanel.add(postLabel);

            JButton showCommentsButton = new JButton("Show All Comments");
            showCommentsButton.addActionListener(_ -> {
                JFrame commentFrame = new JFrame("Comments for Post");
                commentFrame.setSize(600, 600);
                commentFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                commentFrame.setLocationRelativeTo(frame);

                JPanel mainCommentPanel = new JPanel(new BorderLayout());

                JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
                topPanel.setBackground(Color.DARK_GRAY);

                JButton addCommentButton = new JButton("Add a Comment");
                addCommentButton.setPreferredSize(new Dimension(150, 30));

                addCommentButton.addActionListener(e -> {
                    String commentContent = JOptionPane.showInputDialog(commentFrame, "Enter your comment:");
                    if (commentContent != null) {
                        Comment newComment = new Comment(post.getId(), loggedInUser.getId(), commentContent);
                        if (postController.createComment(newComment)) {
                            JOptionPane.showMessageDialog(commentFrame, "Comment added!");
                            commentFrame.dispose();
                            showCommentsButton.doClick();
                        }
                    }
                });

                topPanel.add(addCommentButton);

                mainCommentPanel.add(topPanel, BorderLayout.NORTH);

                JPanel commentPanel = new JPanel();
                commentPanel.setLayout(new BoxLayout(commentPanel, BoxLayout.Y_AXIS));
                ArrayList<Comment> comments = postController.getCommentsByPostId(post.getId());


                for (Comment comment : comments) {
                    JPanel commentPanelItem = new JPanel();
                    commentPanelItem.setLayout(new BoxLayout(commentPanelItem, BoxLayout.Y_AXIS));
                    commentPanelItem.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

                    User commentUser = userController.getUser(comment.getUserId());
                    commentPanelItem.add(new JLabel("<html><b>Comment:</b> " + comment.getContent() + "<br><b>User:</b> " + (commentUser != null ? commentUser.getUsername() : "Unknown User") + "</html>"));
                    commentPanel.add(commentPanelItem);
                }

                mainCommentPanel.add(new JScrollPane(commentPanel), BorderLayout.CENTER);
                commentFrame.add(mainCommentPanel);
                commentFrame.setVisible(true);
            });

            postPanel.add(showCommentsButton);
            mainPanel.add(postPanel);
        }

        frame.add(scrollPane);
        frame.setVisible(true);
    }

    private JFrame createFrame(String title, int width, int height) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        return frame;
    }

    private GridBagConstraints createGBC() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        return gbc;
    }
}
