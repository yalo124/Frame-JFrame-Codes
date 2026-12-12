package practice8.gem;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class MJRCResto extends Frame implements ActionListener {
    Label lblTitle = new Label("Choose Your Order and the number of orders:");
    Checkbox chkSoup = new Checkbox("Soup: P25.00");
    Checkbox chkCoffee = new Checkbox("Coffee: P20.00");
    Checkbox chkSiopao = new Checkbox("Siopao: P15.00");

    TextField txtSoupQty = new TextField("0", 5);
    TextField txtCoffeeQty = new TextField("0", 5);
    TextField txtSiopaoQty = new TextField("0", 5);

    Button btnComputeBill = new Button("Compute Bill");
    Button btnClearAll = new Button("Clear All");
    Label lblTotalBill = new Label("Total Bill is:");
    TextField txtTotalBill = new TextField(15);

    Label lblAmountGiven = new Label("Amount Given:");
    TextField txtAmountGiven = new TextField(15);

    Label lblChange = new Label("Change:");
    TextField txtChange = new TextField(15);

    Button btnComputeChange = new Button("Compute Change");
    Button btnClose = new Button("Close");

    double totalBill = 0.0;

    public MJRCResto() {
        setTitle("MJRC Restaurant");
        setLayout(new FlowLayout());

        txtTotalBill.setEditable(false);
        txtChange.setEditable(false);

        add(lblTitle);
        add(chkSoup);
        add(txtSoupQty);
        add(chkCoffee);
        add(txtCoffeeQty);
        add(chkSiopao);
        add(txtSiopaoQty);

        add(btnComputeBill);
        add(btnClearAll);
        add(lblTotalBill);
        add(txtTotalBill);

        add(lblAmountGiven);
        add(txtAmountGiven);

        add(lblChange);
        add(txtChange);

        add(btnComputeChange);
        add(btnClose);

        btnComputeBill.addActionListener(this);
        btnClearAll.addActionListener(this);
        btnComputeChange.addActionListener(this);
        btnClose.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnComputeBill) {
                int soupQty = Integer.parseInt(txtSoupQty.getText().trim());
                int coffeeQty = Integer.parseInt(txtCoffeeQty.getText().trim());
                int siopaoQty = Integer.parseInt(txtSiopaoQty.getText().trim());

                if (soupQty < 0 || coffeeQty < 0 || siopaoQty < 0) {
                    JOptionPane.showMessageDialog(null, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double bill = 0.0;
                if (chkSoup.getState()) {
                    bill += soupQty * 25.00;
                }
                if (chkCoffee.getState()) {
                    bill += coffeeQty * 20.00;
                }
                if (chkSiopao.getState()) {
                    bill += siopaoQty * 15.00;
                }

                totalBill = bill;
                txtTotalBill.setText(String.valueOf(totalBill));
            } 
            else if (e.getSource() == btnComputeChange) {
                if (txtTotalBill.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please compute the bill first!", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double amountGiven = Double.parseDouble(txtAmountGiven.getText().trim());
                if (amountGiven < 0) {
                    JOptionPane.showMessageDialog(null, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (amountGiven < totalBill) {
                    txtChange.setText("");
                    JOptionPane.showMessageDialog(null, "Kulang Bayad Nyo!", "Message", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    double change = amountGiven - totalBill;
                    txtChange.setText(String.valueOf(change));
                }
            } 
            else if (e.getSource() == btnClearAll) {
                int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to clear?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    chkSoup.setState(false);
                    chkCoffee.setState(false);
                    chkSiopao.setState(false);
                    txtSoupQty.setText("0");
                    txtCoffeeQty.setText("0");
                    txtSiopaoQty.setText("0");
                    txtTotalBill.setText("");
                    txtAmountGiven.setText("");
                    txtChange.setText("");
                    totalBill = 0.0;
                }
            } 
            else if (e.getSource() == btnClose) {
                int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to exit?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );

                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        MJRCResto app = new MJRCResto();
        app.setSize(280, 420);
        app.setLocationRelativeTo(null);
        app.setVisible(true);
    }
}