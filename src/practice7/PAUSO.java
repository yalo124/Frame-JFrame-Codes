package practice7;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PAUSO extends Frame implements ActionListener{
    Label lblSize = new Label("Size:");
    Label lblhowmany = new Label("How many?");
    Label lblbill = new Label("Total bill:");
    Label lblTitle = new Label("Pa-USO Shirts");

    TextField txtmany = new TextField(null, 15);
    TextField txtbill = new TextField(null, 15);

    Button btnOk = new Button("OK");
    Choice ch = new Choice();

    String[] size = {"", "Small", "Medium", "Large"};
    int[] price = {0, 200, 250, 300};

    PAUSO(){
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
        setTitle("Pa-USO Shirts");

        for(String i : size){
            ch.add(i);
        }
        txtbill.setEditable(false);
        btnOk.addActionListener(this);
        btnOk.setPreferredSize(new Dimension(100, 20));
        lblTitle.setFont(new Font(null, Font.BOLD, 15));

        Panel row1 = new Panel();
        row1.add(lblSize); row1.add(ch);
        Panel row2 = new Panel();
        row2.add(lblhowmany); row2.add(txtmany);
        Panel row3 = new Panel();
        row3.add(btnOk);
        Panel row4 = new Panel();
        row4.add(lblbill); row4.add(txtbill);
        add(lblTitle);
        add(row1); add(row2); add(row3); add(row4);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnOk){
            int pick = JOptionPane.showConfirmDialog(null, "Are you sure?", "Conformation Dialog", JOptionPane.YES_NO_OPTION);

            if(pick == JOptionPane.YES_OPTION){
                try {
                    String howmany = txtmany.getText().trim();
                    int index = ch.getSelectedIndex();

                    if(index == 0){
                        throw new Exception("No size input!");
                    }
                    if(howmany.isEmpty()){
                        throw new Exception("No Quantity Input!");
                    }
                    if(!howmany.matches("[1-9][0-9]*")){
                        throw new Exception("Invalid input! Number only please");
                    }

                    int total = price[index] * Integer.parseInt(howmany);
                    txtbill.setText("" + total);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            } else if(pick == JOptionPane.NO_OPTION){
                txtmany.setText("");
                ch.select(0);
            }
        }
    }

   public static void main(String[] args){
        PAUSO shirt = new PAUSO();
        shirt.setSize(250, 320);
        shirt.setLocationRelativeTo(null);
        shirt.setResizable(false);
        shirt.setVisible(true);
   }
}
