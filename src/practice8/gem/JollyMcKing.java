package practice8.gem;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class JollyMcKing extends Frame implements ActionListener {
    Label lblUser = new Label("User Name:");
    Label lblPass = new Label("Password:");
    TextField txtUser = new TextField(15);
    TextField txtPass = new TextField(15);
    Button btnOk = new Button("Ok");

    Label lblOrderHeader = new Label("Choose Your Order:");
    Checkbox chkMeal1 = new Checkbox("Value Meal #1: P25.00");
    Checkbox chkMeal2 = new Checkbox("Value Meal #2: P30.00");
    Checkbox chkMeal3 = new Checkbox("Value Meal #3: P35.00");
    Choice chDrinks = new Choice();

    CheckboxGroup riceGroup = new CheckboxGroup();
    Checkbox rbExtraRice = new Checkbox("Extra Rice", false, riceGroup);
    Checkbox rbNoExtraRice = new Checkbox("No Extra Rice", true, riceGroup);

    Button btnCompute = new Button("Compute");
    Label lblTotal = new Label("Total Bill is:");
    TextField txtTotal = new TextField("0.0", 12);

    Button btnClear = new Button("Clear");
    Button btnClose = new Button("Close");

    final String username = "admin";
    final String password = "admin123";

    public JollyMcKing() {
        setTitle("Jolly McKing");
        setLayout(new FlowLayout());

        txtPass.setEchoChar('*');
        txtTotal.setEditable(false);

        chDrinks.add("Coke");
        chDrinks.add("Sprite");
        chDrinks.add("Iced Tea");

        add(lblUser);
        add(txtUser);
        add(lblPass);
        add(txtPass);
        add(btnOk);

        add(lblOrderHeader);
        add(chkMeal1);
        add(chkMeal2);
        add(chkMeal3);
        add(chDrinks);

        add(rbExtraRice);
        add(rbNoExtraRice);

        add(btnCompute);
        add(lblTotal);
        add(txtTotal);

        add(btnClear);
        add(btnClose);

        setOrderSectionEnabled(false);

        btnOk.addActionListener(this);
        btnCompute.addActionListener(this);
        btnClear.addActionListener(this);
        btnClose.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    private void setOrderSectionEnabled(boolean enabled) {
        lblOrderHeader.setEnabled(enabled);
        chkMeal1.setEnabled(enabled);
        chkMeal2.setEnabled(enabled);
        chkMeal3.setEnabled(enabled);
        chDrinks.setEnabled(enabled);
        rbExtraRice.setEnabled(enabled);
        rbNoExtraRice.setEnabled(enabled);
        btnCompute.setEnabled(enabled);
        lblTotal.setEnabled(enabled);
        txtTotal.setEnabled(enabled);
        btnClear.setEnabled(enabled);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == btnOk) {
                String user = txtUser.getText().trim();
                String pass = txtPass.getText().trim();

                if (user.equals(username) && pass.equals(password)) {
                    setOrderSectionEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Password", "Message", JOptionPane.INFORMATION_MESSAGE);
                }
            } 
            else if (e.getSource() == btnCompute) {
                double total = 0.0;

                if (chkMeal1.getState()) {
                    total += 25.00;
                }
                if (chkMeal2.getState()) {
                    total += 30.00;
                }
                if (chkMeal3.getState()) {
                    total += 35.00; 
                }
                if (rbExtraRice.getState()) {
                    total += 25.00;
                }

                txtTotal.setText(String.valueOf(total));
            } 
            else if (e.getSource() == btnClear) {
                int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to clear?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
    
                if (confirm == JOptionPane.YES_OPTION) {
                    chkMeal1.setState(false);
                    chkMeal2.setState(false);
                    chkMeal3.setState(false);
                    chDrinks.select(0);
                    rbNoExtraRice.setState(true);
                    txtTotal.setText("0.0");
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
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        JollyMcKing app = new JollyMcKing();
        app.setSize(280, 430);
        app.setLocationRelativeTo(null);
        app.setVisible(true);
    }
}