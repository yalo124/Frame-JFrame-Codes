package practice10;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Objects;

public class MJN extends JFrame implements ActionListener, ItemListener{
    String[] School_Level = {"", "NURSERY", "KINDER", "PREP"};
    Double Sub1 = 0.0,Sub2 = 0.0, Sub3=0.0, Total = 0.0;
    JLabel lblName = new JLabel("MJN Book Store"),
            lblTitle = new JLabel("Book Title"),
            lblLvl = new JLabel("Level"),
            lblUnit = new JLabel("Unit Price"),
            lblQuantity = new JLabel("Quantity"),
            lblSubTotal = new JLabel("Sub-Total"),
            lblTotal = new JLabel("Total Amount:");

    JTextField txtUnitEnglish = new JTextField(10),
            txtUnitMath = new JTextField(10),
            txtUnitScience = new JTextField(10),
            txtQuantityEnglish = new JTextField(10),
            txtQuantityMath = new JTextField(10),
            txtQuantityScience = new JTextField(10),
            txtSubEnglish = new JTextField(10),
            txtSubMath = new JTextField(10),
            txtSubScience = new JTextField(10),
            txtTotalAmount = new JTextField(10);

    JCheckBox cbEnglish = new JCheckBox("Everyday English", false),
            cbMath = new JCheckBox("Integrated Mathematics", false),
            cbScience = new JCheckBox("Wonders of Science", false);
    JComboBox<String> English_DropDown = new JComboBox<>(School_Level),
            Math_DropDown = new JComboBox<>(School_Level),
            Science_DropDown = new JComboBox<>(School_Level);

    JButton btnCompute = new JButton("COMPUTE");
    JButton btnClear = new JButton("CLEAR");

    MJN(){
        setTitle("MJN Book Store");
        setLayout(null);
        getContentPane().setPreferredSize(new Dimension(660, 245));
        getContentPane().setBackground(new Color(255, 255,216));
        pack();

        lblName.setBounds(230, 10, 200, 25);
        lblName.setHorizontalAlignment(SwingConstants.CENTER);

        lblTitle.setBounds(43, 48, 100, 22);
        lblLvl.setBounds(222, 48, 60, 22);
        lblUnit.setBounds(335, 48, 90, 22);
        lblQuantity.setBounds(447, 48, 80, 22);
        lblSubTotal.setBounds(553, 48, 90, 22);

        cbEnglish.setBounds(13, 68, 180, 22);
        English_DropDown.setBounds(197, 70, 108, 26);
        txtUnitEnglish.setBounds(317, 70, 108, 26);
        txtQuantityEnglish.setBounds(436, 70, 86, 26);
        txtSubEnglish.setBounds(535, 68, 108, 26);

        cbMath.setBounds(13, 104, 180, 22);
        Math_DropDown.setBounds(197, 106, 108, 26);
        txtUnitMath.setBounds(317, 106, 108, 26);
        txtQuantityMath.setBounds(436, 106, 86, 26);
        txtSubMath.setBounds(535, 104, 108, 26);

        cbScience.setBounds(13, 141, 180, 22);
        Science_DropDown.setBounds(197, 142, 108, 26);
        txtUnitScience.setBounds(317, 142, 108, 26);
        txtQuantityScience.setBounds(436, 142, 86, 26);
        txtSubScience.setBounds(535, 141, 108, 26);

        btnCompute.setBounds(65, 187, 156, 38);
        btnClear.setBounds(233, 187, 133, 38);
        lblTotal.setBounds(432, 193, 100, 22);
        txtTotalAmount.setBounds(535, 190, 108, 28);

        for(JComponent t : new JComponent[]{txtUnitEnglish,txtUnitMath,txtUnitScience, txtQuantityEnglish, txtQuantityMath, txtQuantityScience, txtSubEnglish, txtSubMath, txtSubScience, txtTotalAmount,
                lblName,lblTitle,lblLvl,lblUnit, lblQuantity, lblSubTotal, lblTotal,
                cbEnglish, cbMath, cbScience,
                btnClear, btnCompute,
                English_DropDown, Math_DropDown, Science_DropDown}){
            add(t);
        }

        for(JComponent c : new JComponent[]{English_DropDown, Math_DropDown, Science_DropDown,
                                            txtQuantityEnglish, txtQuantityMath, txtQuantityScience}){
            c.setEnabled(false);
        }
        for(JButton b : new JButton[]{btnCompute, btnClear}){
            b.addActionListener(this);
        }

        for (JComboBox<?> c : new JComboBox[]{English_DropDown, Math_DropDown, Science_DropDown}){
            c.addActionListener(this);
        }

        for (JCheckBox cb : new JCheckBox[]{cbEnglish, cbMath, cbScience}){
            cb.addItemListener(this);
            cb.setOpaque(false);
        }

        for(JTextField f : new JTextField[]{txtUnitEnglish,txtUnitMath,txtUnitScience, txtSubEnglish, txtSubMath, txtSubScience, txtTotalAmount}) {
            f.setEditable(false);
        }

        addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){System.exit(0);}});
    }

    public void actionPerformed(ActionEvent e){
        String englishSelected = (String) English_DropDown.getSelectedItem();
        String mathSelected = (String) Math_DropDown.getSelectedItem();
        String scienceSelected = (String) Science_DropDown.getSelectedItem();

        switch (Objects.requireNonNull(englishSelected)) {
            case "NURSERY" -> txtUnitEnglish.setText("150");
            case "KINDER" -> txtUnitEnglish.setText("200");
            case "PREP" -> txtUnitEnglish.setText("250");
            default -> txtUnitEnglish.setText("");
        }

        switch (Objects.requireNonNull(mathSelected)) {
            case "NURSERY" -> txtUnitMath.setText("150");
            case "KINDER" -> txtUnitMath.setText("200");
            case "PREP" -> txtUnitMath.setText("250");
            default -> txtUnitMath.setText("");
        }

        switch (Objects.requireNonNull(scienceSelected)) {
            case "NURSERY" -> txtUnitScience.setText("150");
            case "KINDER" -> txtUnitScience.setText("200");
            case "PREP" -> txtUnitScience.setText("250");
            default -> txtUnitScience.setText("");
        }

        if (e.getSource() == btnCompute) {
            for (JTextField f : new JTextField[]{txtSubEnglish, txtSubMath, txtSubScience, txtTotalAmount}) {
                f.setText("");
            }

            if (!cbEnglish.isSelected() && !cbMath.isSelected() && !cbScience.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select at least one book.");
                return;
            }

            try {
                Sub1 = computeRow(cbEnglish, txtUnitEnglish, txtQuantityEnglish);
                Sub2 = computeRow(cbMath, txtUnitMath, txtQuantityMath);
                Sub3 = computeRow(cbScience, txtUnitScience, txtQuantityScience);
                Total = Sub1 + Sub2 + Sub3;

                if (cbEnglish.isSelected()) txtSubEnglish.setText(String.valueOf(Sub1));
                if (cbMath.isSelected()) txtSubMath.setText(String.valueOf(Sub2));
                if (cbScience.isSelected()) txtSubScience.setText(String.valueOf(Sub3));
                txtTotalAmount.setText(String.valueOf(Total));
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.WARNING_MESSAGE);
            }
        }
        if(e.getSource() == btnClear){
            int ans = JOptionPane.showConfirmDialog(null, "Are you sure?", "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if(ans == JOptionPane.YES_OPTION){
                clear();
            }
        }
    }

    public void itemStateChanged(ItemEvent e){
        English_DropDown.setEnabled(cbEnglish.isSelected());
        txtQuantityEnglish.setEnabled(cbEnglish.isSelected());
        Math_DropDown.setEnabled(cbMath.isSelected());
        txtQuantityMath.setEnabled(cbMath.isSelected());
        Science_DropDown.setEnabled(cbScience.isSelected());
        txtQuantityScience.setEnabled(cbScience.isSelected());

        if (!cbEnglish.isSelected()) {
            English_DropDown.setSelectedIndex(0);
            txtQuantityEnglish.setText("");
            txtSubEnglish.setText("");
        }

        if (!cbMath.isSelected()) {
            Math_DropDown.setSelectedIndex(0);
            txtQuantityMath.setText("");
            txtSubMath.setText("");
        }

        if (!cbScience.isSelected()) {
            Science_DropDown.setSelectedIndex(0);
            txtQuantityScience.setText("");
            txtSubScience.setText("");
        }

        txtTotalAmount.setText("");

    }

    public void clear(){
        for(JTextField f : new JTextField[]{txtUnitEnglish,txtUnitMath,txtUnitScience, txtQuantityEnglish, txtQuantityMath, txtQuantityScience, txtSubEnglish, txtSubMath, txtSubScience, txtTotalAmount}) {
            f.setText("");
        }
        for(JCheckBox ch : new JCheckBox[]{cbScience, cbEnglish, cbMath}){
            ch.setSelected(false);
        }

        for (JComboBox<?> c : new JComboBox[]{English_DropDown, Math_DropDown, Science_DropDown}){
            c.setSelectedIndex(0);
        }
    }

    private double computeRow(JCheckBox book, JTextField unit, JTextField quantity) {
        if (!book.isSelected()) return 0;

        if (unit.getText().isEmpty()) {
            throw new IllegalArgumentException("Select a level for " + book.getText() + ".");
        }

        int qty;
        try {
            qty = Integer.parseInt(quantity.getText().trim());
        } catch (NumberFormatException ex) {
            qty = 0;
        }

        if (qty <= 0) {
            throw new IllegalArgumentException("Enter a valid quantity for " + book.getText() + ".");
        }

        return Double.parseDouble(unit.getText()) * qty;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MJN frame = new MJN();
            frame.setSize(700, 300);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
        });
    }
}
