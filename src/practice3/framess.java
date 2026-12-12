package practice3;
import java.awt.*;
import java.awt.event.*;

public class framess extends Frame implements ActionListener {
    Label lblname = new Label("Enter your name:");
    TextField txtName = new TextField(15);
    Button BtnClear = new Button("Clear");
    Label lblName = new Label("Enter your name:");
    framess(){
        setLayout(new FlowLayout());
        add(lblname);
        add(txtName);
        add(BtnClear);

        BtnClear.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }

    public static void main(String[] args){
        framess fr = new framess();
        fr.setSize(500, 500);
        fr.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == BtnClear){
            txtName.setText("");
        }
    }
}
