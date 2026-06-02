import java.util.HashMap;

public class LoginSystem {

    private HashMap<String,String> users =
            new HashMap<>();

    public void register(
            String username,
            String password) {

        users.put(username,password);

        System.out.println(
                "Registration Successful");
    }

    public boolean login(
            String username,
            String password) {

        return users.containsKey(username)
                &&
                users.get(username)
                        .equals(password);
    }
}