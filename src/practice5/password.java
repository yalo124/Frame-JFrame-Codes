package practice5;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class password extends Frame implements ActionListener {
    Label lblUser = new Label("Username:", Label.CENTER);
    Label lblPw = new Label("Password:", Label.CENTER);

    TextField txtUser  = new TextField();
    TextField txtPw = new TextField();

    Button btnOk = new Button("Ok");

    final String Username = "Admin";
    final String Password = "12345";
    int count = 0;

    password(){
        setLayout(null);
        setTitle("What's the Password?");

        txtUser.setEchoChar('*');
        txtPw.setEchoChar('*');

        btnOk.addActionListener(this);

        lblUser.setBounds(40, 50, 220, 20);
        txtUser.setBounds(40, 75, 220, 25);
        lblPw.setBounds(40, 115, 220, 20);
        txtPw.setBounds(40, 140, 220, 25);
        btnOk.setBounds(120, 185, 60, 28);

        add(lblUser); add(txtUser);
        add(lblPw); add(txtPw);
        add(btnOk);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                    System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        try{
            String user = txtUser.getText().trim();
            String pAssword = txtPw.getText().trim();
            if (user.isEmpty() || pAssword.isEmpty()) {
                throw new Exception("Empty field");
            }

            if (user.equals(Username) && pAssword.equals(Password)) {
                JOptionPane.showMessageDialog(null, "Password Accepted");
            } else {
                count++;
                JOptionPane.showMessageDialog(null, "Invalid Password");

                if (count == 3) {
                    txtUser.setEnabled(false);
                    txtPw.setEnabled(false);
                    btnOk.setEnabled(false);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Please enter a username and password");
            }
    }

    public static void main(String[] args){
        password PW = new password();
        PW.setSize(300, 250);
        PW.setLocationRelativeTo(null);
        PW.setVisible(true);
    }
}
