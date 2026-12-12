package practice8.neil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MJRC extends Frame implements ActionListener{
    Label lblTitle = new Label("Choose Your Order and the number of orders:");
    Label lblBill = new Label("Total Bill is:");
    Label lblAmount = new  Label("Amount Given");
    Label lblChange = new Label("Change");

    TextField txtSoup = new TextField("0");
    TextField txtCoffee = new TextField("0");
    TextField txtSiopao = new TextField("0");
    TextField txtBill = new TextField("0");
    TextField txtAmount = new TextField("0");
    TextField txtChange = new TextField("0");

    Checkbox cbSoup = new Checkbox("Soup: P25.00", false);
    Checkbox cbCoffee = new Checkbox("Coffee: P20.00", false);
    Checkbox cbSiopao = new Checkbox("Siopao: P15.00", false);

    Button btnBill = new Button("Compute Bill");
    Button btnClear = new Button("Clear");
    Button btnChange = new Button("Compute Change");
    Button btnClose = new Button("Close");

    int bill;

    MJRC(){
        setLayout(null);
        setTitle("MJRC Restaurant");

        for (TextField txtUneditable : new  TextField[]{txtBill, txtChange}){
            txtUneditable.setEditable(false);
        }
        for(Button btnAction : new Button[]{btnBill, btnClear, btnChange, btnClose}){
            btnAction.addActionListener(this);
        }

        lblTitle.setBounds(30, 50, 400, 20);

        cbSoup.setBounds(30, 90, 130, 25);
        txtSoup.setBounds(150, 90, 60, 25);
        cbCoffee.setBounds(30, 125, 130, 25);
        txtCoffee.setBounds(150, 125, 60, 25);
        cbSiopao.setBounds(30, 160, 130, 25);
        txtSiopao.setBounds(150, 160, 60, 25);

        btnBill.setBounds(30, 200, 90, 25);
        btnClear.setBounds(130, 200, 60, 25);

        lblBill.setBounds(120, 245, 100, 25);
        txtBill.setBounds(80, 275, 150, 25);

        lblAmount.setBounds(110, 305, 100, 25);
        txtAmount.setBounds(80, 335, 150, 25);

        lblChange.setBounds(130, 365, 100, 25);
        txtChange.setBounds(80, 395, 150, 25);

        btnChange.setBounds(100, 430, 120, 30);
        btnClose.setBounds(120, 470, 80, 30);

        for(Component c : new Component[]{lblTitle,lblBill, lblAmount, lblChange, txtSoup, txtCoffee,txtSiopao, txtBill, txtAmount, txtChange,
                cbSoup, cbCoffee, cbSiopao, btnBill, btnClear, btnChange, btnClose}){
            add(c);
        }

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        try {
            if(e.getSource() == btnBill) {
                int soup   = Integer.parseInt(txtSoup.getText().trim());
                int coffee = Integer.parseInt(txtCoffee.getText().trim());
                int siopao = Integer.parseInt(txtSiopao.getText().trim());

                bill = 0;
                if(cbSoup.getState())   bill += 25 * soup;
                if(cbCoffee.getState()) bill += 20 * coffee;
                if(cbSiopao.getState()) bill += 15 * siopao;

                txtBill.setText(String.valueOf(bill));
            }

            if(e.getSource() == btnChange){
                int amount = Integer.parseInt(txtAmount.getText().trim());
                if(amount < bill) {
                    throw new Exception("Kulang Bayad Nyo!");
                }
                txtChange.setText(String.valueOf(amount - bill));
            }
        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Invalid input! Numbers only", "Message", JOptionPane.INFORMATION_MESSAGE);
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Message", JOptionPane.INFORMATION_MESSAGE);
        }

        if(e.getSource() == btnClose){
            System.exit(0);
        }

        if(e.getSource() == btnClear){
            for(TextField c : new TextField[]{txtSoup, txtCoffee, txtSiopao, txtBill, txtAmount, txtChange}){
                c.setText("0");
            }
            for(Checkbox c : new Checkbox[]{cbSoup, cbCoffee, cbSiopao}){
                c.setState(false);
            }
            bill = 0;
        }
    }

    public static void main(String[] args){
        MJRC r = new MJRC();
        r.setSize(320,530);
        r.setVisible(true);
        r.setResizable(false);
        r.setLocationRelativeTo(null);
    }
}
