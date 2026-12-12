package practice17;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Registration extends JFrame implements ItemListener,ActionListener {
    JLabel Name = new JLabel("Name:"),
            Age = new JLabel("Age:"),
            Email = new JLabel("Email");

    JTextField txtName = new JTextField(20),
                txtAge = new JTextField(3),
                txtEmail = new JTextField(30);
    JCheckBox Agree = new JCheckBox("I Agree", false);
    JButton submit = new JButton("Submit"),
            reset = new JButton("Reset");

    Registration(){
        setLayout(new FlowLayout());
        submit.setEnabled(false);
        reset.setEnabled(false);

        Agree.addItemListener(this);
        submit.addActionListener(this);
        reset.addActionListener(this);

        add(Name); add(txtName);
        add(Age); add(txtAge);
        add(Email); add(txtEmail);

        add(Agree);
        add(submit); add(reset);

    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == submit){
            Submit();
        }
        if(e.getSource() == reset){
            int ans = JOptionPane.showConfirmDialog(this, "Are you sure?", "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE );
            if(ans == JOptionPane.YES_OPTION){
                Reset();
            }

        }
    }

    public void itemStateChanged(ItemEvent e) {
        int userAge = Integer.parseInt(txtAge.getText().trim());
        String email = txtEmail.getText().trim();
        boolean ages = userAge > 15;
        boolean em = email.contains("@");
        boolean Name = txtName.getText().isEmpty();


        if(ages && em && !(Name) && Agree.isSelected()){
            submit.setEnabled(true);
            reset.setEnabled(true);
        } else {
            submit.setEnabled(false);
            reset.setEnabled(false);
        }

    }

    private void Submit(){
        String summary = "Name: " + txtName.getText() +"\n"+ "Age: " + txtAge.getText()+ "\n" + "Email: " + txtEmail.getText();
        JOptionPane.showMessageDialog(this, summary, "Summary", JOptionPane.INFORMATION_MESSAGE);
    }
    private void Reset(){
        for(JTextField t : new JTextField[]{txtName, txtAge, txtEmail}){
            t.setText("");
        }
        Agree.setSelected(false);
    }

    public static void main(String[] args){

        Registration r = new Registration();
        r.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        r.setSize(500,500);
        r.setVisible(true);
    }
}
