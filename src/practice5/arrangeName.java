package practice5;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class arrangeName extends Frame implements ActionListener {
    Label lblFirst = new Label("First Name:", Label.CENTER);
    Label lblMiddle = new Label("Middle Name:", Label.CENTER);
    Label lblLast = new Label("Last Name:", Label.CENTER);
    Label lblArrange = new Label("Arrange:");

    TextField txtFirst = new TextField();
    TextField txtmiddle = new TextField();
    TextField txtlast = new TextField();
    TextField txtArrange = new TextField();

    Button btnFML = new Button("FML");
    Button btnLFM = new Button("LFM");
    Button btnClose = new Button("Close");

    arrangeName(){
        setLayout(null);
        setTitle("Arrange Your Name");
        Color bg = Color.LIGHT_GRAY;
        setBackground(bg);
        for (Label l : new Label[]{lblLast, lblFirst, lblMiddle, lblArrange}) {
            l.setBackground(bg);
        }

        lblLast.setBounds(20, 40, 260, 20);
        txtlast.setBounds(20, 62, 260, 25);
        lblFirst.setBounds(20, 95, 260, 20);
        txtFirst.setBounds(20, 117, 260, 25);
        lblMiddle.setBounds(20, 150, 260, 20);
        txtmiddle.setBounds(20, 172, 260, 25);
        lblArrange.setBounds(20, 210, 60, 25);
        btnFML.setBounds(90, 210, 80, 25);
        btnLFM.setBounds(180, 210, 80, 25);
        txtArrange.setBounds(20, 250, 260, 25);
        btnClose.setBounds(110, 290, 80, 28);

        txtArrange.setEditable(false);

        btnFML.addActionListener(this);
        btnLFM.addActionListener(this);
        btnClose.addActionListener(this);

        add(lblLast); add(txtlast);
        add(lblFirst); add(txtFirst);
        add(lblMiddle); add(txtmiddle);
        add(lblArrange); add(btnFML); add(btnLFM);
        add(txtArrange); add(btnClose);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnClose) {
            JOptionPane.showMessageDialog(null, "Thank You!");
            System.exit(0);
            return;
        }

        try {
            String fn = txtFirst.getText().trim();
            String ln = txtlast.getText().trim();
            String mn = txtmiddle.getText().trim();

            if(fn.isEmpty() || ln.isEmpty() || mn.isEmpty()) {
                throw new Exception("Empty Field");
            }
            if(!ln.matches("[a-zA-Z .'-]+") || !fn.matches("[a-zA-Z .'-]+") || !mn.matches("[a-zA-Z .'-]+")) {
                throw new Exception("Invalid characters");
            }

            int choice = JOptionPane.showConfirmDialog(null, "Are you sure?", "Confirmation", JOptionPane.YES_NO_OPTION);

            if(choice == JOptionPane.YES_OPTION){
                if(e.getSource() == btnFML){
                    txtArrange.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 12));
                    txtArrange.setText(fn + " " + mn + " " + ln);
                } else if(e.getSource() == btnLFM){
                    txtArrange.setForeground(Color.RED);
                    txtArrange.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 12));
                    txtArrange.setText(ln + " " + fn + " " + mn);
                }
            } else {
                txtFirst.setText("");
                txtlast.setText("");
                txtmiddle.setText("");
                txtArrange.setText("");
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, "Invalid Input!");
        }
    }

    public static void main(String[] args){
        arrangeName an = new arrangeName();
        an.setSize(300,340);
        an.setLocationRelativeTo(null);
        an.setVisible(true);
    }
}
