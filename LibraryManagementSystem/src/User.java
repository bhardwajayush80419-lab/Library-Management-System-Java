public class User {

    int userId;
    String userName;

    User(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    void displayUser() {
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
    }
}