package practice15;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class shoe extends Frame implements ActionListener, ItemListener{

    Choice cbShoes = new Choice();
    String[] shoes = {"", "Adidas", "Nike", "Converse"};
    Button btnAdd = new Button("Add"),
            btnInsert = new Button("Insert"),
            btnRemove = new Button("Remove"),
            btnRemoveAll = new Button("Remove All");

    TextField txtdisplay = new TextField(15),
                txtIndex = new TextField(10),
                txtTotal = new TextField(10);

    shoe(){
        setLayout(new FlowLayout());
        for(String s : shoes) {
            cbShoes.add(s);
        }

        int index = cbShoes.getSelectedIndex();
        int all = cbShoes.getItemCount();
        txtIndex.setText(String.valueOf(index));
        txtTotal.setText(String.valueOf(all));

        add(cbShoes);
        add(txtdisplay);
        add(txtIndex);
        add(txtTotal);
        add(btnAdd);
        add(btnInsert);
        add(btnRemove);
        add(btnRemoveAll);

        btnAdd.addActionListener(this);
        btnInsert.addActionListener(this);
        btnRemove.addActionListener(this);
        btnRemoveAll.addActionListener(this);
        cbShoes.addItemListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }

    public void itemStateChanged(ItemEvent e){
        String word = cbShoes.getSelectedItem();
        txtdisplay.setText(word);
        int index = cbShoes.getSelectedIndex();
        int all = cbShoes.getItemCount();

        txtIndex.setText(String.valueOf(index));
        txtTotal.setText(String.valueOf(all));
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnAdd){
            String input = JOptionPane.showInputDialog(null, "Add element", "title", JOptionPane.INFORMATION_MESSAGE);
            if(input.isEmpty()){
                JOptionPane.showMessageDialog(null, "No input", "Bro why", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Item successfully added", "Bro OKAY", JOptionPane.INFORMATION_MESSAGE);
                cbShoes.add(input);
            }
        }

        if(e.getSource() == btnRemove){
            if(cbShoes.getItemCount()> 0) {
                int selectedIndex = cbShoes.getSelectedIndex();
                cbShoes.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(null, "Empty List", "bro", JOptionPane.INFORMATION_MESSAGE);
            }
        }

        if(e.getSource() == btnRemoveAll){
            if(cbShoes.getItemCount() > 0) {
                cbShoes.removeAll();
            } else {
                JOptionPane.showMessageDialog(null, "Empty List", "bro", JOptionPane.INFORMATION_MESSAGE);

            }
        }
    }

    public static void main(String[] args){
        shoe s = new shoe();
        s.setVisible(true);
        s.setSize(300,300);

    }
}
