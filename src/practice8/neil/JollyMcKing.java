package practice8.neil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JollyMcKing extends Frame implements ActionListener, ItemListener{
    Label lblusername = new Label("User Name:");
    Label lblpassword = new Label("Password:");
    Label lblTitle = new Label("Choose Your Order:");
    Label lblBill = new Label("Total Bill is:");

    TextField txtusername = new TextField(15);
    TextField txtPassword = new TextField(15);
    TextField txtBill = new TextField("0.0",8 );

    Button btnOk = new Button("Ok");
    Button btnCompute = new Button("Compute");
    Button btnClear =new Button("Clear");
    Button btnClose = new Button("Close");

    Checkbox cbMeal1 = new Checkbox("Value Meal #1: P25.00", false);
    Checkbox cbMeal2 = new Checkbox("Value Meal #2: P30.00", false);
    Checkbox cbMeal3 = new Checkbox("Value Meal #3: P35.00", false);

    CheckboxGroup cbg = new CheckboxGroup();
    Checkbox cbExtraRize = new Checkbox("Extra Rice", false, cbg);
    Checkbox cbNoExtraRice = new Checkbox("No Extra Rice", false, cbg);

    Choice ch = new Choice();
    String[] drink = {"Coke", "Sprite", "Royal", "Iced Tea", "Root Beer"};

    String username = "User123";
    String password = "12345";
    double compute;

    JollyMcKing(){
        setLayout(null);
        setTitle("Jolly McKing");

        for (String i : drink){ch.add(i);}
        for(Label lblFalse : new Label[]{lblTitle, lblBill}){lblFalse.setEnabled(false);}

        txtBill.setEditable(false);
        txtBill.setEnabled(false);
        txtPassword.setEchoChar('*');

        for(Checkbox cbfalse : new Checkbox[]{cbMeal1, cbMeal2, cbMeal3, cbExtraRize, cbNoExtraRice}){cbfalse.setEnabled(false);}
        for(Checkbox cbListener : new Checkbox[]{cbMeal1, cbMeal2, cbMeal3, cbExtraRize, cbNoExtraRice}){cbListener.addItemListener(this);}
        for(Button btnFalse : new Button[]{btnCompute, btnClear}){btnFalse.setEnabled(false);}

        ch.setEnabled(false);

        for(Button btnAction : new Button[]{btnOk, btnCompute, btnClear, btnClose}){btnAction.addActionListener(this);}

        lblusername.setBounds(30, 45, 68, 25);
        txtusername.setBounds(110, 45, 160, 25);
        lblpassword.setBounds(30, 80, 60, 25);
        txtPassword.setBounds(110, 80, 160, 25);

        btnOk.setBounds(80, 120, 30, 25);
        lblTitle.setBounds(125, 120, 170, 20);

        cbMeal1.setBounds(80, 150, 150, 25);
        cbMeal2.setBounds(80, 185, 150, 25);
        cbMeal3.setBounds(80, 220, 150, 25);
        ch.setBounds(235, 220, 80, 25);

        cbExtraRize.setBounds(80, 260, 70, 25);
        cbNoExtraRice.setBounds(160, 260, 110, 25);
        btnCompute.setBounds(270, 260, 70, 25);

        lblBill.setBounds(30, 300, 65, 25);
        txtBill.setBounds(105, 300, 160, 25);

        btnClear.setBounds(150, 345, 60, 25);
        btnClose.setBounds(225, 345, 60, 25);

        for (Component c : new Component[]{lblusername, txtusername, lblpassword, txtPassword, btnOk,
                lblTitle, cbMeal1, cbMeal2, cbMeal3, ch, cbExtraRize, cbNoExtraRice,
                btnCompute, lblBill, txtBill, btnClear, btnClose}) {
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
        try{
            if(e.getSource() == btnOk){
                if(password.equals(txtPassword.getText().trim()) && username.equals(txtusername.getText().trim())){
                    for(Label lblTrue : new Label[]{lblTitle, lblBill}){lblTrue.setEnabled(true);}
                    for(Checkbox cbtrue : new Checkbox[]{cbMeal1, cbMeal2, cbMeal3, cbExtraRize, cbNoExtraRice}){cbtrue.setEnabled(true);}
                    for(Button btnTrue : new Button[]{btnCompute, btnClear}){btnTrue.setEnabled(true);}

                    txtBill.setEnabled(true);
                    ch.setEnabled(true);
                } else if (txtPassword.getText().isBlank() && txtusername.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "Username and Password is empty", "Message", JOptionPane.INFORMATION_MESSAGE);
                }else if (txtPassword.getText().isBlank() || txtusername.getText().isBlank()){
                    JOptionPane.showMessageDialog(null, "Textfield is empty", "Message", JOptionPane.INFORMATION_MESSAGE);
                } else{
                    JOptionPane.showMessageDialog(null, "Invalid Password", "Message", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Message", JOptionPane.INFORMATION_MESSAGE);
        }

        if(e.getSource() == btnClear){

            int pick = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear?", "Clear", JOptionPane.YES_NO_OPTION);
            if(pick == JOptionPane.YES_OPTION) {
                for (Checkbox cbstate : new Checkbox[]{cbMeal1, cbMeal2, cbMeal3}) {
                    cbstate.setState(false);
                }

                cbg.setSelectedCheckbox(null);
                compute = 0;
                txtBill.setText("");
            }
        }

        if(e.getSource() == btnCompute)txtBill.setText(String.valueOf(compute));
        if(e.getSource() == btnClose)System.exit(0);
    }

    @Override
    public void itemStateChanged(ItemEvent e){
        compute = 0;
        if(cbMeal1.getState()) compute += 25;
        if(cbMeal2.getState()) compute +=30;
        if(cbMeal3.getState())compute += 35;
        if(cbExtraRize.getState())compute += 5;
    }

    public static void main(String[] args){
        JollyMcKing f = new JollyMcKing();
        f.setSize(380, 410);
        f.setLocationRelativeTo(null);
        f.setResizable(false);
        f.setVisible(true);
    }
}
