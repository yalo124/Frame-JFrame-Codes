package practice23;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BookStore extends JFrame implements ActionListener{
    JLabel lblPlease = new JLabel("PLEASE PICK A BOOK:");
    JLabel lblEdition = new JLabel("EDITION"),
            lblPrice = new JLabel("PRICE:"),
            lblSales = new JLabel("SALES AMOUNT:"),
            lblQuantity = new JLabel("Quantity:");

    JComboBox<String> Books = new JComboBox<>(new String[]{"", "JAVA PROGRAMMING", "C# PROGRAMMING", "PYTHON PROGRAMMING", "PHP PROGRAMMING"});
    JRadioButton rb1st = new JRadioButton("1st Edition", true),
                rb2nd = new JRadioButton("2nd Edition", false),
            rb3rd = new JRadioButton("3rd Edition", false),
            rb4th = new JRadioButton("4th Edition", false);

    JCheckBox chDiscount = new JCheckBox("With Discount");

    JTextField txtPrice = new JTextField(5),
                txtQuality = new JTextField(5),
                txtSales = new JTextField(5);

    JButton btnCompute = new JButton("COMPUTE"),
            btnClear = new JButton("CLEAR");

    ButtonGroup btnGrp = new ButtonGroup();

    int[] BookPrice = {500, 600, 550, 650};
    int[] EditionPrice = {50,100,150,200};

    double discount = 0.90;


    BookStore(){
        setLayout(new FlowLayout());


        btnCompute.addActionListener(this);

        btnGrp.add(rb1st);
        btnGrp.add(rb2nd);
        btnGrp.add(rb3rd);
        btnGrp.add(rb4th);


        add(lblPlease); add(Books);
        add(lblEdition); add(rb1st); add(rb2nd); add(rb3rd); add(rb4th);

        add(chDiscount); add(lblPrice); add(txtPrice);
        add(lblQuantity); add(txtQuality); add(lblSales); add(txtSales);

        add(btnCompute); add(btnClear);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCompute) {
            int idx = Books.getSelectedIndex();
            if (idx <= 0) {
                JOptionPane.showMessageDialog(this, "Please pick a book.");
                return;
            }
            int quantity;
            try {
                quantity = Integer.parseInt(txtQuality.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid quantity.");
                return;
            }

            int edIdx = rb1st.isSelected() ? 0 : rb2nd.isSelected() ? 1 : rb3rd.isSelected() ? 2 : 3;
            int unitPrice = BookPrice[idx - 1] + EditionPrice[edIdx];
            double total = unitPrice * quantity;

            if (chDiscount.isSelected() && idx == 1) {
                total *= discount;
            }

            txtPrice.setText(String.valueOf(unitPrice));
            txtSales.setText(String.format("%.2f", total));
        }
    }

    public static void main(String[] args){
        BookStore bs = new BookStore();
        bs.setSize(600,600);
        bs.setVisible(true);
    }
}
