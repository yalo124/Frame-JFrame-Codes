package practice8.genesis;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class JollyMcKing extends Frame implements ActionListener {
    String correctPassword = "5678";
    String priceMeal1 = "25.00", priceMeal2 = "30.00", priceMeal3 = "35.00", priceExtraRice = "25.00";
    Label lblUser = new Label("User Name");
    Label lblPass = new Label("Password:");
    Label lblChoose = new Label("Choose Your Order:");
    Label lblTotal = new Label("Total Bill is:");
    TextField txtUser = new TextField(15);
    TextField txtPass = new TextField(15);
    TextField txtTotal = new TextField("0.0", 15);
    Button btnOk = new Button("Ok");
    Button btnCompute = new Button("Compute");
    Button btnClear = new Button("Clear");
    Button btnClose = new Button("Close");
    Checkbox chkMeal1 = new Checkbox("Value Meal #1:  P25.00");
    Checkbox chkMeal2 = new Checkbox("Value Meal #2:  P30.00");
    Checkbox chkMeal3 = new Checkbox("Value Meal #3:  P35.00");
    Choice chDrink = new Choice();
    CheckboxGroup cbGroup = new CheckboxGroup();
    Checkbox dummyRad = new Checkbox("", false, cbGroup);
    Checkbox radExtra = new Checkbox("Extra Rice", false, cbGroup);
    Checkbox radNoExtra = new Checkbox("No Extra Rice", false, cbGroup);

    JollyMcKing() {
        setTitle("Jolly McKing");
        setLayout(null);
        createCmpnts();
        setOrderEnabled(false);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void createCmpnts() {
        lblUser.setBounds(30, 40, 80, 20); add(lblUser);
        txtUser.setBounds(120, 40, 170, 20); add(txtUser);
        lblPass.setBounds(30, 70, 80, 20); add(lblPass);
        txtPass.setBounds(120, 70, 170, 20); add(txtPass);
        txtPass.setEchoChar('*');
        btnOk.setBounds(300, 70, 70, 20); add(btnOk); btnOk.addActionListener(this);
        lblChoose.setBounds(120, 110, 150, 20); add(lblChoose);
        chkMeal1.setBounds(120, 140, 200, 20); add(chkMeal1);
        chkMeal2.setBounds(120, 170, 200, 20); add(chkMeal2);
        chkMeal3.setBounds(60, 200, 200, 20); add(chkMeal3);
        chDrink.add("Coke"); chDrink.add("Sprite"); chDrink.add("Royal");
        chDrink.setBounds(270, 200, 90, 20); add(chDrink);
        radExtra.setBounds(30, 235, 110, 20); add(radExtra);
        radNoExtra.setBounds(150, 235, 120, 20); add(radNoExtra);
        btnCompute.setBounds(280, 235, 100, 20); add(btnCompute); btnCompute.addActionListener(this);
        lblTotal.setBounds(30, 275, 90, 20); add(lblTotal);
        txtTotal.setBounds(120, 275, 240, 20); add(txtTotal);
        txtTotal.setEditable(false);
        btnClear.setBounds(120, 315, 80, 25); add(btnClear); btnClear.addActionListener(this);
        btnClose.setBounds(220, 315, 80, 25); add(btnClose); btnClose.addActionListener(this);
    }

    public void setOrderEnabled(boolean state) {
        lblChoose.setEnabled(state);
        chkMeal1.setEnabled(state); chkMeal2.setEnabled(state); chkMeal3.setEnabled(state);
        chDrink.setEnabled(state);
        radExtra.setEnabled(state); radNoExtra.setEnabled(state);
        btnCompute.setEnabled(state);
        lblTotal.setEnabled(state); txtTotal.setEnabled(state);
        btnClear.setEnabled(state);
    }

    public void checkPass() {
        String enteredPassword = txtPass.getText();
        if (enteredPassword.equals(correctPassword)) {
            setOrderEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Invalid Password");
            setOrderEnabled(false);
        }
    }

    public void computeBill() {
        double total = 0;
        try {
            if (chkMeal1.getState()) total = total + Double.parseDouble(priceMeal1);
            if (chkMeal2.getState()) total = total + Double.parseDouble(priceMeal2);
            if (chkMeal3.getState()) total = total + Double.parseDouble(priceMeal3);
            if (radExtra.getState()) total = total + Double.parseDouble(priceExtraRice);
            txtTotal.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid Input!");
        }
    }

    public void clearOrder() {
        int ans = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (ans == JOptionPane.YES_OPTION) {
            chkMeal1.setState(false);
            chkMeal2.setState(false);
            chkMeal3.setState(false);
            chDrink.select(0);
            dummyRad.setState(true);
            txtTotal.setText("0.0");
        }
    }

    public void closeForm() {
        int ans = JOptionPane.showConfirmDialog(null, "Are you sure you want to exit?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (ans == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnOk) checkPass();
        else if (e.getSource() == btnCompute) computeBill();
        else if (e.getSource() == btnClear) clearOrder();
        else if (e.getSource() == btnClose) closeForm();
    }

    public static void main(String args[]) {
        JollyMcKing jm = new JollyMcKing();
        jm.setSize(420, 370);
        jm.setLocationRelativeTo(null);
        jm.setVisible(true);
    }
}
