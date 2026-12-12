package practice19;
import java.awt.*;
import java.awt.event.*;
import java.util.Objects;
import javax.swing.*;

public class milktea extends JFrame implements ActionListener, ItemListener{
    String[] flavors = {"", "Classic", "Taro", "Matcha"};

    JLabel lblname = new JLabel("Name"),
            lblquantity = new JLabel("Quantity"),
            lblflavors = new JLabel("Flavors"),
            lblAddons = new JLabel("Add-ons");

    JTextField name = new JTextField(20),
                quantity = new JTextField(2),
                sizedisplay = new JTextField(10),
                addonsdisplay = new JTextField(20);

    JTextArea receipt = new JTextArea();

    JComboBox Milktea = new JComboBox(flavors);

    JCheckBox pearls = new JCheckBox("Pearls"),
                cream_cheese = new JCheckBox("Cream and cheese");

    JRadioButton small = new JRadioButton("Small"),
                medium = new JRadioButton("Medium"),
                large = new JRadioButton("Large");
    JButton order = new JButton("Order"),
            clear = new JButton("Clear");
    int size = 0, addons = 0, quantityDrink, price = 0, priceFlavor = 0;
    milktea(){

        ButtonGroup group = new ButtonGroup();
        group.add(small);
        group.add(medium);
        group.add(large);
        setLayout(new FlowLayout());
        JLabel q = new JLabel();
        q.add(pearls);
        q.add(cream_cheese);


        JPanel p = new JPanel();
        p.add(small);
        p.add(medium);
        p.add(large);

        receipt.setEditable(false);

        small.addItemListener(this);
        medium.addItemListener(this);
        large.addItemListener(this);
        pearls.addItemListener(this);
        cream_cheese.addItemListener(this);

        order.addActionListener(this);
        clear.addActionListener(this);

       add(lblname); add(name);
       add(lblflavors); add(Milktea);
       add(lblAddons); add(q); add(addonsdisplay);
       add(pearls); add(cream_cheese);
       add(small); add(medium); add(large); add(sizedisplay);
       add(lblquantity); add(quantity);
       add(order); add(clear);
       add(receipt);

    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == order) {
            try {
                if(name.getText().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Please input name", "Warning", JOptionPane.WARNING_MESSAGE);
                    name.requestFocus();
                    lblname.setForeground(Color.RED);
                } else {
                    String flavor = (String) Milktea.getSelectedItem();
                    lblname.setForeground(Color.black);

                    switch(Objects.requireNonNull(flavor)){
                        case "" -> priceFlavor = 0;
                        case "Classic" -> priceFlavor = 70;
                        case "Taro" -> priceFlavor = 85;
                        case "Matcha" -> priceFlavor = 95;
                    }
                    if(quantity.getText().isEmpty()){
                        JOptionPane.showMessageDialog(this, "Please input quantity", "Warning", JOptionPane.WARNING_MESSAGE);
                        lblquantity.setForeground(Color.RED);

                    } else {
                        quantityDrink = Integer.parseInt(quantity.getText().trim());
                        lblquantity.setForeground(Color.BLACK);

                        price = (priceFlavor + size + addons) * quantityDrink;

                        String flavorss = (String )Milktea.getSelectedItem();
                        String resibo = "Name: " + name.getText() +"\n" +
                                "Flavor: " +  flavorss + "\n" +
                                "Size: " +  sizedisplay.getText() + "\n" +
                                "Add-ons" + addonsdisplay.getText() + "\n" +
                                "Quantity: "  + quantity.getText() + "\n" +
                                "Price: " + price;

                        receipt.setText(resibo);

                    }


                }



            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "WARNING", JOptionPane.WARNING_MESSAGE);
            }


        }
    }

    private void reset(){
        name.setText("");
        quantity.setText("");
        sizedisplay.setText("");
        addonsdisplay.setText("");
    }

    public void itemStateChanged(ItemEvent e) {
        if(medium.isSelected()){
            size = 15;
            sizedisplay.setText("Medium");
        } else if(large.isSelected()){
            size = 30;
            sizedisplay.setText("Large");
        } else if(small.isSelected()){
            size = 0;
            sizedisplay.setText("Small");
        }
        String text = "";

        if(pearls.isSelected()){
            addons+= 10;
            text += " Pearls";
        }

        if(cream_cheese.isSelected()){
            addons += 20;
            text += " Cream Cheese";
        }

        addonsdisplay.setText(text);
    }

    public static void main(String[] args) {
        milktea m = new milktea();
        m.setSize(500,500);
        m.setVisible(true);
    }

}
