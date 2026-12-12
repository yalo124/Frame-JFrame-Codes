package practice13;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class login extends Frame implements ActionListener {
    String username = "admin", password = "java123";
    int count = 0;

    Label lblUsername = new Label("Username:"),
        lblPassword = new Label("Password:");

    TextField txtUsername = new TextField(15),
            txtPassword = new TextField(15);

    Button btnShowHide = new Button("Show/Hide"),
            btnClear = new Button("Clear"),
            btnLogin = new Button("Login"),
            btnExit = new Button("Exit");

    login(){
        setLayout(new FlowLayout());

        txtPassword.setEchoChar('*');
        btnLogin.addActionListener(this);
        btnShowHide.addActionListener(this);
        btnClear.addActionListener(this);
        btnExit.addActionListener(this);

        add(lblUsername); add(txtUsername);
        add(lblPassword); add(txtPassword);
        add(btnClear);
        add(btnExit);
        add(btnShowHide);
        add(btnLogin);

        addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnLogin){
            String InputUser = txtUsername.getText().trim(), InputPassword = txtPassword.getText().trim();

            if(InputUser.equals(username) && InputPassword.equals(password)){
                JOptionPane.showMessageDialog(null, "Welcome " + username, "Message" , JOptionPane.INFORMATION_MESSAGE);
                lblUsername.setForeground(Color.GREEN);
                lblPassword.setForeground(Color.green);
            } else {
                JOptionPane.showMessageDialog(null, "Wrong password", "Message",JOptionPane.INFORMATION_MESSAGE);
                count++;
                lblUsername.setForeground(Color.red);
                lblPassword.setForeground(Color.red);

                if(count == 3){
                    btnLogin.setEnabled(false);
                    JOptionPane.showMessageDialog(null, "Out of tries", "Message", JOptionPane.INFORMATION_MESSAGE);
                }
            }


        }

        if (e.getSource() == btnShowHide) {
            if (txtPassword.getEchoChar() != (char) 0) {
                // Currently masked -> show password
                txtPassword.setEchoChar((char) 0);
                btnShowHide.setLabel("Hide"); // Optional: update button text
            } else {
                // Currently visible -> mask password
                txtPassword.setEchoChar('*');
                btnShowHide.setLabel("Show"); // Optional: update button text
            }
        }

        if(e.getSource() == btnClear){
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure?", "Message", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if(ans == JOptionPane.YES_OPTION){
                Clear();
            }
        }

        if(e.getSource() == btnExit){
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure?", "Message", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if(ans == JOptionPane.YES_OPTION){
                System.exit(0);
            }
        }
    }

    public void Clear(){
        txtPassword.setText("");
        txtUsername.setText("");
        txtUsername.requestFocus();
    }

    public static void main(String[] args) {
        login l = new login();
        l.setSize(500,300);
        l.setVisible(true);
        l.setLocationRelativeTo(null);
    }

}
