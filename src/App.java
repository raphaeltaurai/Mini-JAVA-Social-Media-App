// Mini Social Media Platform.

import java.io.*;
import java.util.*;

// User interface define basic user actions
interface Postable {
    void createPost(String content);
}

// ABSTRACT CLASS defines the structure for a user
abstract class User implements Postable {
    protected String username;
    protected int followersCount;
    protected ArrayList<String> posts = new ArrayList<>();

    public User(String username) {
        this.username = username;
        this.followersCount = 0;
    }

    public abstract void follow(User user);

    public void showProfile() {
        System.out.println("\n--- " + username + "'s Profile ---");
        System.out.println("Followers: " + followersCount);
        System.out.println("Posts:");
        for (String post : posts) {
            System.out.println("- " + post);
        }
    }
}

// Regular user that can follow and post
class RegularUser extends User {
    private ArrayList<User> following = new ArrayList<>();

    public RegularUser(String username) {
        super(username);
    }

    @Override
    public void createPost(String content) {
        posts.add(content);
        System.out.println(username + " posted: " + content);
    }

    @Override
    public void follow(User user) {
        if (following.contains(user)) {
            System.out.println(username + " already follows " + user.username);
        } else {
            following.add(user);
            user.followersCount++;
            System.out.println(username + " followed " + user.username);
        }
    }

    public ArrayList<User> getFollowing() {
        return following;
    }
}

// MAIN APPLICATION
public class App {
    private static HashMap<String, RegularUser> users = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "social_data.txt";

    public static void main(String[] args) throws IOException {
        System.out.println("=== Welcome to MiniSocial ===");

        boolean running = true;
        while (running) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Create User");
            System.out.println("2. Create Post");
            System.out.println("3. Follow User");
            System.out.println("4. Show Profile");
            System.out.println("5. Save Data");
            System.out.println("6. Load Data");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> createUser();
                case 2 -> createPost();
                case 3 -> followUser();
                case 4 -> showProfile();
                case 5 -> saveDataToFile();
                case 6 -> loadDataFromFile();
                case 7 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }

        System.out.println("Goodbye!");
    }

    // Create a new user
    private static void createUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        if (users.containsKey(username)) {
            System.out.println("User already exists!");
        } else {
            RegularUser user = new RegularUser(username);
            users.put(username, user);
            System.out.println("User created: " + username);
        }
    }

    // Create a post
    private static void createPost() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        RegularUser user = users.get(username);

        if (user != null) {
            System.out.print("Enter your post: ");
            String content = scanner.nextLine();
            user.createPost(content);
        } else {
            System.out.println("User not found!");
        }
    }

    // Follow another user
    private static void followUser() {
        System.out.print("Enter your username: ");
        String followerName = scanner.nextLine();
        System.out.print("Enter username to follow: ");
        String followeeName = scanner.nextLine();

        RegularUser follower = users.get(followerName);
        RegularUser followee = users.get(followeeName);

        if (follower != null && followee != null) {
            follower.follow(followee);
        } else {
            System.out.println("One or both users not found!");
        }
    }

    // Show profile info
    private static void showProfile() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        RegularUser user = users.get(username);

        if (user != null) {
            user.showProfile();
        } else {
            System.out.println("User not found!");
        }
    }

    // FUNCTION: Save users and posts to file
    private static void saveDataToFile() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (RegularUser user : users.values()) {
                writer.write("User:" + user.username + "\n");
                for (String post : user.posts) {
                    writer.write("Post:" + post + "\n");
                }
            }
        }
        System.out.println("Data saved to " + FILE_NAME);
    }

    //Load users and posts from file
    private static void loadDataFromFile() throws IOException {
        users.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            RegularUser currentUser = null;
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("User:")) {
                    String username = line.substring(5);
                    currentUser = new RegularUser(username);
                    users.put(username, currentUser);
                } else if (line.startsWith("Post:") && currentUser != null) {
                    String post = line.substring(5);
                    currentUser.createPost(post);
                }
            }
        }
        System.out.println("Data loaded successfully.");
    }
}

/*public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        System.out.println(677889777);

        String name = "Shawn";
        System.out.println("My name is " + name);

        int myAge = 26;
        System.out.println("I am " + myAge + " years old.");

        int myHeight = 70; // height in inches
        float myWeight = 150.5f; // weight in pounds
        char myEyeColor = 'B'; // B for Brown
        boolean isMarried = false;

        System.out.printf("%d %f %c %b", myHeight, myWeight, myEyeColor, isMarried);


    }

    public class Student{
        
    }
}*/
