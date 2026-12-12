package practice8.rafael;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JMcKing extends JFrame implements ActionListener {
    JLabel lblUser = new JLabel("User Name:");
    JLabel lblPass = new JLabel("Password:");
    JLabel lblOrder = new JLabel("Choose Your Order:");
    JLabel lblTotal = new JLabel("Total Bill is:");

    JTextField txtUser = new JTextField(15);
    JPasswordField txtPass = new JPasswordField(15);
    JTextField txtTotal = new JTextField("0.0", 15);

    JCheckBox cb1 = new JCheckBox("Value Meal #1: P25.00");
    JCheckBox cb2 = new JCheckBox("Value Meal #2: P30.00");
    JCheckBox cb3 = new JCheckBox("Value Meal #3: P35.00");

    String[] drinks = {"Coke", "Sprite", "Royal"};
    JComboBox<String> cmbDrinks = new JComboBox<>(drinks);

    JRadioButton rbExtra = new JRadioButton("Extra Rice");
    JRadioButton rbNoExtra = new JRadioButton("No Extra Rice");
    ButtonGroup bg = new ButtonGroup();

    JButton btnOk = new JButton("Ok");
    JButton btnCompute = new JButton("Compute");
    JButton btnClear = new JButton("Clear");
    JButton btnClose = new JButton("Close");

    public JMcKing() {
        setTitle("Jolly McKing");
        setSize(300, 320);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        txtTotal.setEditable(false);
        bg.add(rbExtra);
        bg.add(rbNoExtra);

        add(lblUser);
        add(txtUser);
        add(lblPass);
        add(txtPass);
        add(btnOk);
        add(lblOrder);
        add(cb1);
        add(cb2);
        add(cb3);
        add(cmbDrinks);
        add(rbExtra);
        add(rbNoExtra);
        add(btnCompute);
        add(lblTotal);
        add(txtTotal);
        add(btnClear);
        add(btnClose);

        cb1.setEnabled(false);
        cb2.setEnabled(false);
        cb3.setEnabled(false);
        cmbDrinks.setEnabled(false);
        rbExtra.setEnabled(false);
        rbNoExtra.setEnabled(false);
        btnCompute.setEnabled(false);
        btnClear.setEnabled(false);
        txtTotal.setEnabled(false);

        btnOk.addActionListener(this);
        btnCompute.addActionListener(this);
        btnClear.addActionListener(this);
        btnClose.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnOk) {
            String pass = new String(txtPass.getPassword());
            if (pass.equals("password")) {
                cb1.setEnabled(true);
                cb2.setEnabled(true);
                cb3.setEnabled(true);
                cmbDrinks.setEnabled(true);
                rbExtra.setEnabled(true);
                rbNoExtra.setEnabled(true);
                btnCompute.setEnabled(true);
                btnClear.setEnabled(true);
                txtTotal.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid Password");
            }
        }

        if (e.getSource() == btnCompute) {
            try {
                double total = 0;
                if (cb1.isSelected()) {
                    total = total + 25.0;
                }
                if (cb2.isSelected()) {
                    total = total + 30.0;
                }
                if (cb3.isSelected()) {
                    total = total + 35.0;
                }
                if (rbExtra.isSelected()) {
                    total = total + 25.0;
                }
                txtTotal.setText("" + total);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid Input!");
            }
        }

        if (e.getSource() == btnClear) {
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (ans == JOptionPane.YES_OPTION) {
                cb1.setSelected(false);
                cb2.setSelected(false);
                cb3.setSelected(false);
                bg.clearSelection();
                cmbDrinks.setSelectedIndex(0);
                txtTotal.setText("0.0");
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
        new JMcKing();
    }
}