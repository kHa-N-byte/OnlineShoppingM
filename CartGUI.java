import javax.swing.*;
import java.awt.event.*;

public class CartGUI extends JFrame implements ActionListener {

    JTextField txtProductId, txtProductName, txtQuantity, txtPrice;
    JButton btnAdd, btnShowAll, btnClear, btnExit;
    JTextArea txtShowAll;

    public CartGUI() {
        setTitle("Cart Management System");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbTitle = new JLabel("Add Item to Cart");
        lbTitle.setBounds(20, 0, 150, 20);
        add(lbTitle);

        JLabel lbProductId = new JLabel("Product ID:");
        lbProductId.setBounds(20, 30, 80, 20);
        add(lbProductId);

        txtProductId = new JTextField();
        txtProductId.setBounds(110, 30, 150, 20);
        add(txtProductId);

        JLabel lbProductName = new JLabel("Product Name:");
        lbProductName.setBounds(20, 60, 90, 20);
        add(lbProductName);

        txtProductName = new JTextField();
        txtProductName.setBounds(110, 60, 150, 20);
        add(txtProductName);

        JLabel lbQuantity = new JLabel("Quantity:");
        lbQuantity.setBounds(20, 90, 80, 20);
        add(lbQuantity);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(110, 90, 150, 20);
        add(txtQuantity);

        JLabel lbPrice = new JLabel("Price:");
        lbPrice.setBounds(20, 120, 80, 20);
        add(lbPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(110, 120, 150, 20);
        add(txtPrice);

        btnAdd = new JButton("Add to Cart");
        btnAdd.setBounds(20, 150, 120, 25);
        add(btnAdd);
        btnAdd.addActionListener(this);

        btnShowAll = new JButton("Show Cart");
        btnShowAll.setBounds(150, 150, 120, 25);
        add(btnShowAll);
        btnShowAll.addActionListener(this);

        btnClear = new JButton("Clear");
        btnClear.setBounds(20, 180, 120, 25);
        add(btnClear);
        btnClear.addActionListener(this);

        btnExit = new JButton("Exit");
        btnExit.setBounds(150, 180, 120, 25);
        add(btnExit);
        btnExit.addActionListener(this);

        txtShowAll = new JTextArea();
        txtShowAll.setEditable(false);

        JScrollPane scroll = new JScrollPane(txtShowAll);
        scroll.setBounds(280, 30, 300, 400);
        add(scroll);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {
            addToCart();
        } else if (e.getSource() == btnShowAll) {
            showCart();
        } else if (e.getSource() == btnClear) {
            clearFields();
        } else if (e.getSource() == btnExit) {
            System.exit(0);
        }
    }

    private void addToCart() {
        String productId = txtProductId.getText();
        String productName = txtProductName.getText();
        String quantity = txtQuantity.getText();
        String price = txtPrice.getText();

        if (!productId.isEmpty() && !productName.isEmpty() && !quantity.isEmpty() && !price.isEmpty()) {
            CartItem item = new CartItem(productId, productName, quantity, price);
            CartManager cm = new CartManager();
            cm.addItemToCart(item);
            JOptionPane.showMessageDialog(this, "Item added to cart!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
        }
    }

    private void showCart() {
        CartManager cm = new CartManager();
        CartItem[] items = cm.getAllCartItems();

        StringBuilder output = new StringBuilder();
        double total = 0.0;

        for (CartItem item : items) {
            output.append(item.showInfo()).append("\n");
            total += item.getTotalPrice();
        }

        output.append("\nTotal: $").append(String.format("%.2f", total));
        txtShowAll.setText(output.toString());
    }

    private void clearFields() {
        txtProductId.setText("");
        txtProductName.setText("");
        txtQuantity.setText("");
        txtPrice.setText("");
        txtShowAll.setText("");
    }

    public static void main(String[] args) {
        new CartGUI();
    }
}