public class CartItem {
    private String productId;
    private String productName;
    private int quantity;
    private double price;

    public CartItem(String productId, String productName, String quantity, String price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = Integer.parseInt(quantity);
        this.price = Double.parseDouble(price);
    }

    public CartItem(String dataLine) {
        String[] data = dataLine.split(",");
        this.productId = data[0];
        this.productName = data[1];
        this.quantity = Integer.parseInt(data[2]);
        this.price = Double.parseDouble(data[3]);
    }

    public double getTotalPrice() {
        return quantity * price;
    }

    public String toString() {
        return productId + "," + productName + "," + quantity + "," + price + "\n";
    }

    public String showInfo() {
        return "Product ID: " + productId + "\n" +
                "Name: " + productName + "\n" +
                "Quantity: " + quantity + "\n" +
                "Price: $" + String.format("%.2f", price) + "\n" +
                "Total: $" + String.format("%.2f", getTotalPrice()) + "\n";
    }
}