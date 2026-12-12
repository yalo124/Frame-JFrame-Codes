package practice8.rafael;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MJRCR extends JFrame implements ActionListener {
    JLabel lblTitle = new JLabel("Choose Your Order and the number of orders:");
    JLabel lblTotal = new JLabel("Total Bill is:");
    JLabel lblAmount = new JLabel("Amount Given:");
    JLabel lblChange = new JLabel("Change:");

    JCheckBox cbSoup = new JCheckBox("Soup: P25.00");
    JCheckBox cbCoffee = new JCheckBox("Coffee: P20.00");
    JCheckBox cbSiopao = new JCheckBox("Siopao: P15.00");

    JTextField txtSoup = new JTextField("0", 10);
    JTextField txtCoffee = new JTextField("0", 10);
    JTextField txtSiopao = new JTextField("0", 10);
    JTextField txtTotal = new JTextField(20);
    JTextField txtAmount = new JTextField(20);
    JTextField txtChange = new JTextField(20);

    JButton btnBill = new JButton("Compute Bill");
    JButton btnClear = new JButton("Clear All");
    JButton btnChange = new JButton("Compute Change");
    JButton btnClose = new JButton("Close");

    public MJRCR() {
        setTitle("MJRC Restaurant");
        setSize(280, 380);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        txtTotal.setEditable(false);
        txtChange.setEditable(false);

        add(lblTitle);
        add(cbSoup);
        add(txtSoup);
        add(cbCoffee);
        add(txtCoffee);
        add(cbSiopao);
        add(txtSiopao);
        add(btnBill);
        add(btnClear);
        add(lblTotal);
        add(txtTotal);
        add(lblAmount);
        add(txtAmount);
        add(lblChange);
        add(txtChange);
        add(btnChange);
        add(btnClose);

        btnBill.addActionListener(this);
        btnClear.addActionListener(this);
        btnChange.addActionListener(this);
        btnClose.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBill) {
            try {
                int q1 = Integer.parseInt(txtSoup.getText());
                int q2 = Integer.parseInt(txtCoffee.getText());
                int q3 = Integer.parseInt(txtSiopao.getText());

                if (q1 < 0 || q2 < 0 || q3 < 0) {
                    JOptionPane.showMessageDialog(null, "Invalid Input!");
                    return;
                }

                double total = 0;
                if (cbSoup.isSelected()) {
                    total = total + (q1 * 25.0);
                }
                if (cbCoffee.isSelected()) {
                    total = total + (q2 * 20.0);
                }
                if (cbSiopao.isSelected()) {
                    total = total + (q3 * 15.0);
                }

                txtTotal.setText("" + total);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid Input!");
            }
        }

        if (e.getSource() == btnChange) {
            try {
                double total = Double.parseDouble(txtTotal.getText());
                double amt = Double.parseDouble(txtAmount.getText());

                if (amt < 0) {
                    JOptionPane.showMessageDialog(null, "Invalid Input!");
                    return;
                }

                if (amt < total) {
                    txtChange.setText("");
                    JOptionPane.showMessageDialog(null, "Kulang Bayad Nyo!");
                } else {
                    double change = amt - total;
                    txtChange.setText("" + change);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid Input!");
            }
        }

        if (e.getSource() == btnClear) {
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) {
                cbSoup.setSelected(false);
                cbCoffee.setSelected(false);
                cbSiopao.setSelected(false);
                txtSoup.setText("0");
                txtCoffee.setText("0");
                txtSiopao.setText("0");
                txtTotal.setText("");
                txtAmount.setText("");
                txtChange.setText("");
            }
        }

        if (e.getSource() == btnClose) {
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new MJRCR();
    }
}