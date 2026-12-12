package practice1;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class fst_lesson extends Frame implements ActionListener{
    Label lblName = new Label("Enter your name:"),
            lblGreetings = new Label("Hello There!"),
            lblNoGreetings = new Label();

    TextField txtName = new TextField(15),
                txtgetName = new TextField(15);
    Button btnClear = new Button("Clear"),
            btnDisplay = new Button("Display"),
            btnClose = new Button("Close");

    Font myFont = new Font("SansSerif", Font.BOLD + Font.ITALIC,20);

    fst_lesson(){
        setLayout(new FlowLayout());
        lblGreetings.setForeground(Color.BLUE);
        lblGreetings.setBackground(Color.YELLOW);
        lblGreetings.setFont(myFont);

        add(lblGreetings);
        add(lblName);
        add(txtName);
        add(txtgetName);
        add(btnClear); btnClear.addActionListener(this);
        add(btnDisplay); btnDisplay.addActionListener(this);
        add(btnClose); btnClose.addActionListener(this);
        add(lblNoGreetings);

        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {System.exit(0);}
        });
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnClear) {
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear?", "Confirm", JOptionPane.WARNING_MESSAGE, JOptionPane.YES_NO_OPTION);
            if(ans == JOptionPane.YES_OPTION){
                txtName.setText("");
            }
        } else if(e.getSource() == btnDisplay){
            txtgetName.setText("Hi " + txtName.getText());
            btnClose.setEnabled(true);
        } else {
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure you want to close?", "Confirm", JOptionPane.WARNING_MESSAGE, JOptionPane.YES_NO_OPTION);
            if(ans == JOptionPane.YES_OPTION){
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        fst_lesson f = new fst_lesson();
        f.setSize(500,500);
        f.setVisible(true);
        f.setLocationRelativeTo(null);
    }
}
