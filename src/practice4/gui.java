package practice4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class gui extends Frame implements ActionListener{
    Label lblName=new Label("Enter your name:");
    Button btnOk=new Button("OK");
    String Nameko;
    TextField txtName=new TextField("Marlon James");
    Font fontKo = new Font("Arial", Font.PLAIN, 15);
    gui(){
        setLayout(new FlowLayout());
        txtName.setEchoChar('@');
        txtName.setEditable(false);
        txtName.setFont(fontKo);
        btnOk.addActionListener(this);
        add(lblName);
        add(txtName);
        add(btnOk);
        Nameko = txtName.getName();
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnOk){
            txtName.setText("Ok");
        }
    }

    public static void main(String[] args){
        gui g = new gui();
        g.setSize(300,300);
        g.setVisible(true);
    }
}
