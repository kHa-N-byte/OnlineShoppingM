import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class CartManager {
    private String path;

    public CartManager() {
        path = "F:\\Fcodes\\Shopping Cart System\\src\\cartITEAMS";
    }

    public void addItemToCart(CartItem item) {
        try {
            FileWriter writer = new FileWriter(path, true);
            writer.write(item.toString());
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public CartItem[] getAllCartItems() {
        try {
            File file = new File(path);
            if (!file.exists()) {
                return new CartItem[0];
            }

            Scanner sc = new Scanner(file);
            int count = 0;
            while (sc.hasNextLine()) {
                sc.nextLine();
                count++;
            }
            sc.close();

            CartItem[] items = new CartItem[count];
            sc = new Scanner(file);
            int index = 0;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                items[index++] = new CartItem(line);
            }
            sc.close();
            return items;
        } catch (Exception e) {
            e.printStackTrace();
            return new CartItem[0];
        }
    }
}
