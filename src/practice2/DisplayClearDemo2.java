package practice2;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class DisplayClearDemo2 extends Frame implements ActionListener, TextListener{
    Label lblName = new Label("Enter your name:");
    TextField txt1 = new TextField(15),
                txt2 = new TextField("Sample Frame"),
                txt3 = new TextField("Sample Frame size 25", 25),
                txt4 = new TextField("Welcome to Java AWT");

    Button btnDisplay = new Button("Display"),
            btnClear = new Button("Clear"),
            btnNoLabel = new Button("Reset All");

    DisplayClearDemo2(){
        setLayout(new FlowLayout());
        txt2.setEnabled(false);
        txt3.setEditable(false);
        txt1.setEchoChar('*');
        txt4.setEditable(false);
        btnDisplay.setEnabled(false);
        btnNoLabel.setEnabled(false);

        add(lblName);
        add(txt1); add(txt2); add(txt3); add(txt4);
        add(btnDisplay); add(btnClear); add(btnNoLabel);
        btnDisplay.addActionListener(this);
        btnClear.addActionListener(this);
        btnNoLabel.addActionListener(this);
        txt1.addTextListener(this);
        addWindowListener(new WindowAdapter(){public void windowClosing(WindowAdapter e){System.exit(0);}});
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnDisplay){
            String age = JOptionPane.showInputDialog(null, "Enter age", "Age Input", JOptionPane.INFORMATION_MESSAGE);
            txt2.setText("Hello " + txt1.getText().trim());
            txt3.setText("You are " + age + " years old!");
        }
        if(e.getSource() == btnClear) {
               int ans = JOptionPane.showConfirmDialog(null, "Are you sure?", "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
               if(ans == JOptionPane.YES_OPTION){
                   txt2.setText("");
                   txt3.setText("");
                   btnDisplay.setEnabled(true);
                   btnNoLabel.setEnabled(true);
               }
        }
        if(e.getSource()==btnNoLabel){
            reset();
        }
    }

    public void textValueChanged(TextEvent e) {
        if(txt1.getText().trim().length() > 0) {
            btnDisplay.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Please input name!");
            txt1.requestFocus();
            btnDisplay.setEnabled(false);
        }
    }

    public void reset(){
        txt1.setText("");
        txt2.setText("Sample Frame");
        txt3.setText("Sample Frame size 25");
        txt4.setText("Welcome to Java AWT");
        txt2.setEnabled(false);
        txt3.setEditable(false);
        txt4.setEditable(false);
    }
    public static void main(String[] args){
        DisplayClearDemo2 d = new DisplayClearDemo2();
        d.setSize(300,200);
        d.setVisible(true);
        d.setLocationRelativeTo(null);
    }
}
