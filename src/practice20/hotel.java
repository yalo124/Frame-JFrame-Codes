package practice20;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class hotel extends JFrame implements ItemListener, ActionListener {
    String[] arrayRooms = {"", "Standard", "Deluxe" , "Suite"};
    int r = 0, b = 0, ext =0, a = 0, stayCharged = 0;
    double c = 0.0, discount = 0.0, total = 0.0;

    
    JLabel GuestName = new JLabel("Name: "),
            room = new JLabel("Room: "),
            stay = new JLabel("Night Stay: "),
            paymentmode = new JLabel("Mode of Payment: "),
            nec = new JLabel("Necessitities: "),
            airpot = new JLabel("Airport Pick-up: ");

    JTextField txtname = new JTextField(20),
                txtstay = new JTextField(4),
                txtTotal = new JTextField(5);

    JComboBox rooms = new JComboBox(arrayRooms);

    JRadioButton card = new JRadioButton("Card", false),
                    cash = new JRadioButton("Cash", false);

    ButtonGroup bg = new ButtonGroup();

    JCheckBox breakfast = new JCheckBox("BreakFast"),
                ExtraBed = new JCheckBox("Extra Bed"),
                Airportpickup = new JCheckBox("Airport Pick Up");

    JTextArea BookingLog = new JTextArea();

    JButton okay = new JButton("Okay");



    hotel(){
        setLayout(new FlowLayout());

        bg.add(card);
        bg.add(cash);
        
        rooms.addItemListener(this);
        breakfast.addItemListener(this);
        ExtraBed.addItemListener(this);
        Airportpickup.addItemListener(this);

        okay.addActionListener(this);

        add(GuestName); add(txtname);
        add(room); add(rooms);
        add(stay); add(txtstay);
        add(paymentmode); add(card); add(cash);
        add(nec); add(breakfast); add(ExtraBed);
        add(airpot); add(Airportpickup);
        add(txtTotal);
        add(okay);
       // add(room);

    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == okay) {

            if(txtname.getText().isEmpty() && txtstay.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Insert Required input!");
            } else {

                int nightss = Integer.parseInt(txtstay.getText().trim());
                stayCharged = (r + b + ext) * nightss;
                if(nightss >= 5) {
                    discount = ((r + b + ext) * nightss) *0.10;
                } 
                total = stayCharged - discount + a + c;

                txtTotal.setText(String.valueOf(total));

                

            }
        }
    }

    public void itemStateChanged(ItemEvent e){
         String pickedroom = (String) rooms.getSelectedItem();

         switch(pickedroom){
            case "Standard" -> r = 1500;
            case "Deluxe" -> r = 2500;
            case "Suite" -> r = 4000;
         }


         if(card.isSelected()){
            c = 0.03;
         } else {
            c = 0;
         }

         if(breakfast.isSelected()) {
            b = 250;
         }

         if(ExtraBed.isSelected()) {
            ext = 500;
         }

         if(Airportpickup.isSelected()){
            a = 800;
         }
    }

    public static void main(String[] args) {
        hotel h = new hotel();
        h.setSize(500,500);
        h.setVisible(true);
        h.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
