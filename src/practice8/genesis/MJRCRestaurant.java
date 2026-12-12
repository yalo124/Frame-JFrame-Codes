package practice8.genesis;
import javax.swing.*;
import java.awt.event.*;

public class MJRCRestaurant extends JFrame {
    JLabel lblTitle, lblAmount, lblChange;
    JCheckBox chkSoup, chkCoffee, chkSiopao;
    JTextField txtSoup, txtCoffee, txtSiopao;
    JButton btnComputeBill, btnClearAll, btnComputeChange, btnClose;
    JLabel lblTotalBill;
    JTextField txtTotal, txtAmount, txtChange;
    final double SOUP_PRICE = 25.00;
    final double COFFEE_PRICE = 20.00;
    final double SIOPAO_PRICE = 15.00;

    public void createForm() {
        setTitle("MJRC Restaurant");
        setSize(420, 480);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);


        lblTitle = new JLabel("Choose Your Order and the number of orders:");
        lblTitle.setBounds(20, 10, 350, 25);
        add(lblTitle);
        chkSoup = new JCheckBox("Soup: P25.00");
        chkSoup.setBounds(20, 45, 130, 25);
        add(chkSoup);
        txtSoup = new JTextField("0");
        txtSoup.setBounds(160, 45, 220, 25);
        add(txtSoup);
        chkCoffee = new JCheckBox("Coffee: P20.00");
        chkCoffee.setBounds(20, 80, 130, 25);
        add(chkCoffee);
        txtCoffee = new JTextField("0");
        txtCoffee.setBounds(160, 80, 220, 25);
        add(txtCoffee);
        chkSiopao = new JCheckBox("Siopao: P15.00");
        chkSiopao.setBounds(20, 115, 130, 25);
        add(chkSiopao);
        txtSiopao = new JTextField("0");
        txtSiopao.setBounds(160, 115, 220, 25);
        add(txtSiopao);
        btnComputeBill = new JButton("Compute Bill");
        btnComputeBill.setBounds(20, 155, 120, 25);
        add(btnComputeBill);
        btnClearAll = new JButton("Clear All");
        btnClearAll.setBounds(145, 155, 90, 25);
        add(btnClearAll);
        lblTotalBill = new JLabel("Total Bill is:");
        lblTotalBill.setBounds(245, 155, 100, 25);
        add(lblTotalBill);
        txtTotal = new JTextField();
        txtTotal.setBounds(20, 190, 360, 25);
        txtTotal.setEditable(false);
        add(txtTotal);
        lblAmount = new JLabel("Amount Given:");
        lblAmount.setBounds(160, 225, 120, 25);
        add(lblAmount);
        txtAmount = new JTextField();
        txtAmount.setBounds(20, 255, 360, 25);
        add(txtAmount);
        lblChange = new JLabel("Change:");
        lblChange.setBounds(180, 290, 100, 25);
        add(lblChange);
        txtChange = new JTextField();
        txtChange.setBounds(20, 320, 360, 25);
        txtChange.setEditable(false);
        add(txtChange);
        btnComputeChange = new JButton("Compute Change");
        btnComputeChange.setBounds(130, 360, 150, 25);
        add(btnComputeChange);
        btnClose = new JButton("Close");
        btnClose.setBounds(160, 395, 90, 25);
        add(btnClose);
    }

    public void computeBill() {
        try {
            int soupOrders = Integer.parseInt(txtSoup.getText());
            int coffeeOrders = Integer.parseInt(txtCoffee.getText());
            int siopaoOrders = Integer.parseInt(txtSiopao.getText());
            double total = 0;
            if (chkSoup.isSelected()) {
                total = total + (SOUP_PRICE * soupOrders);
            }
            if (chkCoffee.isSelected()) {
                total = total + (COFFEE_PRICE * coffeeOrders);
            }
            if (chkSiopao.isSelected()) {
                total = total + (SIOPAO_PRICE * siopaoOrders);
            }
            txtTotal.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    public void computeChange() {
        try {
            double total = Double.parseDouble(txtTotal.getText());
            double amount = Double.parseDouble(txtAmount.getText());
            if (amount < total) {
                JOptionPane.showMessageDialog(this, "Kulang Bayad Nyo!");
            } else {
                double change = amount - total;
                txtChange.setText(String.valueOf(change));
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    public void clearAll() {
        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to clear?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            chkSoup.setSelected(false);
            chkCoffee.setSelected(false);
            chkSiopao.setSelected(false);
            txtSoup.setText("0");
            txtCoffee.setText("0");
            txtSiopao.setText("0");
            txtTotal.setText("");
            txtAmount.setText("");
            txtChange.setText("");
        }
    }

    public void closeForm() {
        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public void addActions() {
        btnComputeBill.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                computeBill();
            }
        });
        btnClearAll.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearAll();
            }
        });
        btnComputeChange.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                computeChange();
            }
        });
        btnClose.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                closeForm();
            }
        });
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                closeForm();
            }
        });
    }

    public MJRCRestaurant() {
        createForm();
        addActions();
    }

    public static void main(String[] args) {
        MJRCRestaurant resto = new MJRCRestaurant();
        resto.setLocationRelativeTo(null);
        resto.setVisible(true);
    }
}