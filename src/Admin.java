public class Admin {

    private final String adminUser =
            "admin";

    private final String adminPass =
            "1234";

    public boolean login(
            String user,
            String pass) {

        return user.equals(adminUser)
                &&
                pass.equals(adminPass);
    }

    public void showInventory(
            GroceryStore store) {

        System.out.println(
                "\n===== INVENTORY =====");

        store.showProducts();
    }
}