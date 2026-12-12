package practice5;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;

public class mysteryWord extends Frame implements ActionListener {
    Label lblTitle = new Label("What's the WORD! That's the WORD!");
    Label lblmystery = new Label("Mystery Word:");
    Label lblAnswer = new Label("Answer:");

    int Count = 0;
    String mystery;

    TextField txtdisplayMystery = new TextField(30);
    TextField txtAnswer = new TextField(30);
    Button btnFinal = new Button("Final Answer!");
    mysteryWord(){
        setLayout(null);
        setTitle("What's the Mystery Word?");

        try {
            mystery = JOptionPane.showInputDialog(null, "What is the mystery word?", "Mystery Word",JOptionPane.QUESTION_MESSAGE);
            if (mystery == null || mystery.trim().isEmpty()){
                throw new Exception("Invalid mystery word");
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid input!");
            System.exit(0);
        }
        txtdisplayMystery.setText(mystery);
        txtdisplayMystery.setEchoChar('*');
        txtdisplayMystery.setEditable(false);

        lblTitle.setBounds(50, 50, 250, 20);
        lblmystery.setBounds(30, 80, 90, 20);
        txtdisplayMystery.setBounds(120, 80, 160, 25);
        lblAnswer.setBounds(30, 120, 90, 20);
        txtAnswer.setBounds(120, 120, 160, 25);
        btnFinal.setBounds(120, 160, 120, 30);

        btnFinal.addActionListener(this);

        add(lblTitle);
        add(lblmystery);
        add(lblAnswer);
        add(txtdisplayMystery);
        add(txtAnswer);
        add(btnFinal);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

    }

    public void actionPerformed(ActionEvent e){
        try{
            String answer = txtAnswer.getText().trim();
            if(answer.isEmpty()){
                throw new Exception("Empty answer");
            }

            if(answer.equals(mystery)){
                JOptionPane.showMessageDialog(null, "CORRECT!!!");
                System.exit(0);
            } else {
                Count++;
                if(Count == 3){
                    JOptionPane.showMessageDialog(null, "GAME OVER!!");
                    btnFinal.setEnabled(false);
                    txtAnswer.setEditable(false);
                } else {
                    JOptionPane.showMessageDialog(null, "TRY AGAIN!!!");
                }
            }
        } catch (Exception ex){
            JOptionPane.showMessageDialog(null, "Please enter an answer.");
        }
        txtAnswer.setText("");
    }
    public static void main(String[] args){

        mysteryWord mW = new mysteryWord();
        mW.setSize(350, 240);
        mW.setLocationRelativeTo(null);
        mW.setVisible(true);

    }
}
