public class UserSystem {
    private User[] users;
    private double totalEarning = 0.0;
    private double totalDue = 0.0;

    public UserSystem() {
        this.users = new User[10];
    }  

    public User[] getUsers() {
        return users;   
    }


    public void addUser(User user) {
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) {
                users[i] = user;
                return;
            }
        }
        System.out.println("User system is full. Cannot add more users.");
    }

    public User getUserById(String userId) {
        for (User user : users) {
            if (user != null && user.getUserId().equalsIgnoreCase(userId)) {
                return user;
            }
        }
        return null;
    }

    public double getTotalEarning() {
        for (User user : users) {
            if (user != null) {
                totalEarning += user.getTotalAmountPaid();
            }
        }
        return totalEarning;
    }

    public double getTotalDue() {
        for (User user : users) {
            if (user != null) {
                totalDue += user.getTotalAmountDue();
            }
        }
        return totalDue;

    }
}
