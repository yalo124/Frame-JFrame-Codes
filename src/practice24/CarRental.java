package practice24;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CarRental extends JFrame implements ItemListener {
    JTextField txtCustomerName = new JTextField( 20);

    JComboBox<String> cbBrand = new JComboBox<>(new String[]{"","Toyota", "Honda", "Mitsubishi"}),
                        cbModel = new JComboBox<>(new String[]{"--Select--"}),
                        cbMembership = new JComboBox<>(new String[]{"None", "Silver", "Gold"});

    JComboBox<Integer> cbDays = new JComboBox<>();

    JRadioButton rbSelfDrive = new JRadioButton("Self-Drive", true),
                rbWithDriver = new JRadioButton("With Driver", false);

    ButtonGroup chGroup = new ButtonGroup();

    JCheckBox chInsurance = new JCheckBox("Insurance", false),
                chGPS = new JCheckBox("GPS", false);

    JTextArea txtSummary = new JTextArea(5,10);

    JButton compute = new JButton("Compute");

    String[] ToyotaModels = new String[]{"Vios", "Innova"},
            HondaModels = new String[]{"City ", "CR-V "},
            MitsubishiModels = new String[]{"Mirage", "Montero "};

    int[] ToyotaPrice = new int[]{1800, 2800},
            HondaPrice = new int[]{2000,3500},
            MitsubishiPrice = new int[]{1500, 4000};

    double[] discountpercentage = new double[]{0.0, 0.05, 0.10};
    int modelPrice, driver = 0, insurance = 0, gps = 0, daily_charge = 0;
    double total = 0, vat = 0;
    String word = "", word2 = "";

    public CarRental(){
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cbBrand.addItemListener(this);
        cbModel.addItemListener(this);
        rbSelfDrive.addItemListener(this);
        rbWithDriver.addItemListener(this);
        chInsurance.addItemListener(this);
        chGPS.addItemListener(this);
        compute.addActionListener(e -> Compute());

        for(int i = 1; i<= 30; i++){
            cbDays.addItem(i);
        }

        chGroup.add(rbSelfDrive);
        chGroup.add(rbWithDriver);

        add(txtCustomerName);
        add(cbBrand);
        add(cbModel);
        add(cbMembership);
        add(cbDays);
        add(rbSelfDrive);
        add(rbWithDriver);
        add(chInsurance);
        add(chGPS);
        add(compute);
        add(txtSummary);
    }

    public void itemStateChanged(ItemEvent e){
        if (e.getSource() == cbBrand && e.getStateChange() == ItemEvent.SELECTED) {
            cbModel.removeAllItems();
            cbModel.addItem("--Select--");
            String[] models;
            switch (cbBrand.getSelectedItem().toString()) {
                case "Toyota":     models = ToyotaModels;     break;
                case "Honda":      models = HondaModels;      break;
                case "Mitsubishi": models = MitsubishiModels; break;
                default:           models = new String[0];
            }
            for (String m : models) {
                cbModel.addItem(m);
            }
        }
        if (e.getSource() == cbModel) {
            int idx = cbModel.getSelectedIndex() - 1;
            modelPrice = 0;
            if (idx >= 0) {
                switch (cbBrand.getSelectedItem().toString()) {
                    case "Toyota":     modelPrice = ToyotaPrice[idx];     break;
                    case "Honda":      modelPrice = HondaPrice[idx];      break;
                    case "Mitsubishi": modelPrice = MitsubishiPrice[idx]; break;
                }
            }
        }
        driver = rbWithDriver.isSelected() ? 800 : 0;
        insurance = chInsurance.isSelected() ? 300 : 0;
        gps = chGPS.isSelected() ? 150 : 0;
    }

    private void Compute(){
        int days =0;

        if(cbDays.getSelectedItem() == null){
            JOptionPane.showMessageDialog(this, "Pleaser input a day", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            days =(int)cbDays.getSelectedItem();
        }

        double discountedPercentage = discountpercentage[cbMembership.getSelectedIndex()];

        daily_charge = (modelPrice + driver + insurance) * days;

        double discountedPrice = (daily_charge * discountedPercentage);

        double subtotal = daily_charge - discountedPrice + gps;
        vat = subtotal * 0.12;

        total = subtotal + vat;

        if(chInsurance.isSelected()) word += " Insurance";
        if(chGPS.isSelected()) word += " GPS";
        if(rbWithDriver.isSelected())word2 = "With Driver";
        if(rbSelfDrive.isSelected())word2 = "Self Drive";

        if(txtCustomerName.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please input a name", "Warning", JOptionPane.WARNING_MESSAGE);
        }

        if (txtCustomerName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please input a name", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cbModel.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Please select a brand and model", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if(!txtCustomerName.getText().isEmpty()){
            txtSummary.setText("Name: " + txtCustomerName.getText() + "\n" +
                    "Brand: " + cbBrand.getSelectedItem() + "\n" +
                    "Model: " + cbModel.getSelectedItem() + "\n" +
                    "Days: " + cbDays.getSelectedItem() + "\n" +
                    "Membership: " + cbMembership.getSelectedItem() + "\n" +
                    "Drive: " + word2 + "\n" +
                    "Add-ons: " + word + "\n" +
                    "Total: " + total);
        }
    }

    public static void main(String[] args){
        CarRental cr = new CarRental();
        cr.setSize(500,500);
        cr.setLocationRelativeTo(null);
        cr.setVisible(true);
    }
}