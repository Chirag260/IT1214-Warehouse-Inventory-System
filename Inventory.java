import java.util.HashMap;

public class Inventory {
    private HashMap<String, Item> items = new HashMap<>();

    // Add item
    public void addItem(Item item) {
        items.put(item.getItemId(), item);
        System.out.println("Item added successfully.");
    }

    // Remove item
    public void removeItem(String itemId) {
        if (items.remove(itemId) != null) {
            System.out.println("Item removed successfully.");
        } else {
            System.out.println("Item not found.");
        }
    }

    // Update quantity
    public void updateQuantity(String itemId, int quantity) {
        Item item = items.get(itemId);
        if (item != null) {
            item.setQuantity(quantity);
            System.out.println("Quantity updated.");
        } else {
            System.out.println("Item not found.");
        }
    }

    // Search by ID
    public Item searchById(String itemId) {
        return items.get(itemId);
    }

    // Search by name
    public void searchByName(String name) {
        boolean found = false;
        for (Item item : items.values()) {
            if (item.getItemName().equalsIgnoreCase(name)) {
                System.out.println(item);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Item not found.");
        }
    }

    // Display all
    public void displayAll() {
        if (items.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        for (Item item : items.values()) {
            System.out.println(item);
        }
    }
}
