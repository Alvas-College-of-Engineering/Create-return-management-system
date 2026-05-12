import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Product {
    int id;
    String name;
    int stock;

    Product(int id, String name, int stock) {
        this.id = id;
        this.name = name;
        this.stock = stock;
    }
}

class ReturnRequest {
    int returnId;
    int productId;
    int quantity;
    String status;

    ReturnRequest(int returnId, int productId, int quantity) {
        this.returnId = returnId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = "Pending";
    }
}

public class ReturnGUI extends JFrame {

    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<ReturnRequest> returns = new ArrayList<>();

    JTextField txtReturnId, txtProductId, txtQuantity;
    JTextArea output;

    ReturnGUI() {
        setTitle("Return Management System");
        setSize(400, 400);
        setLayout(new FlowLayout());

        add(new JLabel("Return ID"));
        txtReturnId = new JTextField(10);
        add(txtReturnId);

        add(new JLabel("Product ID"));
        txtProductId = new JTextField(10);
        add(txtProductId);

        add(new JLabel("Quantity"));
        txtQuantity = new JTextField(10);
        add(txtQuantity);

        JButton btnRequest = new JButton("Request Return");
        JButton btnProcess = new JButton("Process Return");
        JButton btnView = new JButton("View Returns");

        add(btnRequest);
        add(btnProcess);
        add(btnView);

        output = new JTextArea(10, 30);
        add(new JScrollPane(output));

        // Sample Data
        products.add(new Product(1, "Laptop", 10));
        products.add(new Product(2, "Phone", 20));

        // Button Actions
        btnRequest.addActionListener(e -> requestReturn());
        btnProcess.addActionListener(e -> processReturn());
        btnView.addActionListener(e -> viewReturns());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void requestReturn() {
        int rid = Integer.parseInt(txtReturnId.getText());
        int pid = Integer.parseInt(txtProductId.getText());
        int qty = Integer.parseInt(txtQuantity.getText());

        returns.add(new ReturnRequest(rid, pid, qty));
        output.setText("Return Requested\n");
    }

    void processReturn() {
        int rid = Integer.parseInt(txtReturnId.getText());

        for (ReturnRequest r : returns) {
            if (r.returnId == rid) {
                for (Product p : products) {
                    if (p.id == r.productId) {
                        p.stock += r.quantity;
                        r.status = "Approved";
                        output.setText("Return Processed\n");
                        return;
                    }
                }
            }
        }
        output.setText("Return Not Found\n");
    }

    void viewReturns() {
        String result = "";
        for (ReturnRequest r : returns) {
            result += "ID: " + r.returnId +
                      " Product: " + r.productId +
                      " Qty: " + r.quantity +
                      " Status: " + r.status + "\n";
        }
        output.setText(result);
    }

    public static void main(String[] args) {
        new ReturnGUI();
    }
}