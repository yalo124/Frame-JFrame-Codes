package practice21;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.*;

public class order extends JFrame implements ItemListener, ActionListener {
    JLabel lblq1 = new JLabel("Qty:"),
            lblq2 = new JLabel("Qty:"),
            lblq3 = new JLabel("Qty:"),
            lbldrk1= new JLabel("Drinks:"),
            lbldrk2= new JLabel("Drinks:"),
            lbldrk3= new JLabel("Drinks:"),
            lblTotal1= new JLabel("TOTAL"),
            lblTotal2= new JLabel("TOTAL"),
            lblTotal3= new JLabel("TOTAL"),
            lblAmountDue= new JLabel("AMOUNT DUE");

    JTextField txtQty1 = new JTextField(5),
            txtQty2 = new JTextField(5),
            txtQty3 = new JTextField(5),
            txtTl1 = new JTextField(5),
            txtTl2 = new JTextField(5),
            txtTl3 = new JTextField(5),
            txtAD1 = new JTextField(5);


    JCheckBox cbMeal1 = new JCheckBox("Value meal 1 P30"),
            cbMeal2 = new JCheckBox("Value meal 2 P40"),
            cbMeal3 = new JCheckBox("Value meal 3 P50");

    JRadioButton reg1 = new JRadioButton("regular", false),
            reg2 = new JRadioButton("regular", false),
            reg3 = new JRadioButton("regular", false),
            up1 = new JRadioButton("upsize(+10)", false),
            up2 = new JRadioButton("upsize(+10)", false),
            up3 = new JRadioButton("upsize(+10)", false);

    int total1 = 0, total2 = 0, total3=0, amountDue = 0;
    int Qty1 = 0, Upsize1 = 0, meal1 = 0;
    int Qty2 = 0, Upsize2 = 0, meal2 = 0;
    int Qty3 = 0, Upsize3 = 0, meal3 = 0;

    JButton btnClear = new JButton("CLEAR"),
            btnCOMPUTE = new JButton("COMPUTE");

    ButtonGroup rbgroup1 = new ButtonGroup(),
                rbgroup2 = new ButtonGroup(),
                rbgroup3 = new ButtonGroup();

    order(){
        setLayout(new FlowLayout());
        setTitle("Fast Food");
        for(JTextField txtUneditable : new JTextField[]{txtQty1, txtQty2, txtQty3, txtTl1, txtTl2, txtTl3, txtAD1}){
            txtUneditable.setEditable(false);
        }

        for(JTextField txtUnable : new JTextField[]{txtQty1, txtQty2, txtQty3, txtTl1, txtTl2, txtTl3}){
            txtUnable.setEnabled(false);
        }

        for(JCheckBox cbItem : new JCheckBox[]{cbMeal1, cbMeal2,cbMeal3}){
            cbItem.addItemListener(this);
        }

        for(JRadioButton radioFunction : new JRadioButton[]{reg1, reg2, reg3, up1, up2 , up3}){
            radioFunction.setEnabled(false);
            radioFunction.addItemListener(this);
        }

        for(JButton actionBtn : new JButton[]{btnClear, btnCOMPUTE}){
            actionBtn.addActionListener(this);
        }

        rbgroup1.add(reg1);
        rbgroup1.add(up1);
        rbgroup2.add(reg2);
        rbgroup2.add(up2);
        rbgroup3.add(reg3);
        rbgroup3.add(up3);

        add(cbMeal1); add(lblq1);  add(txtQty1); add(lbldrk1); add(reg1); add(up1);add(lblTotal1); add(txtTl1);
        add(cbMeal2); add(lblq2);  add(txtQty2); add(lbldrk2); add(reg2); add(up2); add(lblTotal2);add(txtTl2);
        add(cbMeal3); add(lblq3);  add(txtQty3);  add(lbldrk3); add(reg3); add(up3); add(lblTotal3);add(txtTl3);
        add(btnClear); add(btnCOMPUTE); add(lblAmountDue); add(txtAD1);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCOMPUTE) {
            try {
                if (cbMeal1.isSelected()) Qty1 = getQty(txtQty1);
                if (cbMeal2.isSelected()) Qty2 = getQty(txtQty2);
                if (cbMeal3.isSelected()) Qty3 = getQty(txtQty3);

                total1 = Compute(Qty1, Upsize1, meal1);
                total2 = Compute(Qty2, Upsize2, meal2);
                total3 = Compute(Qty3, Upsize3, meal3);
                amountDue = total1 + total2 + total3;

                txtAD1.setText(String.valueOf(amountDue));
                txtTl1.setText(String.valueOf(total1));
                txtTl2.setText(String.valueOf(total2));
                txtTl3.setText(String.valueOf(total3));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantity must be a whole number", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == btnClear) {
            Clear();
        }
    }

    public void itemStateChanged(ItemEvent e){
        if(cbMeal1.isSelected()){
            for(JTextField txtEnable : new JTextField[]{txtQty1,txtTl1}){
                txtEnable.setEnabled(true);
            }

            for(JRadioButton radioUnable : new JRadioButton[]{reg1, up1 }){
                radioUnable.setEnabled(true);
            }
            txtQty1.setEditable(true);
            if (e.getSource() == cbMeal1) reg1.setSelected(true);

            Upsize1 =  up1.isSelected() ? 10 : 0;
            meal1 = cbMeal1.isSelected() ? 30 : 0;

        } else {
            Reset(txtQty1, txtTl1, reg1, up1,rbgroup1);
        }

        if(cbMeal2.isSelected()){
            for(JTextField txtEnable : new JTextField[]{txtQty2,txtTl2}){
                txtEnable.setEnabled(true);
            }

            for(JRadioButton radioUnable : new JRadioButton[]{reg2, up2}){
                radioUnable.setEnabled(true);
            }

            txtQty2.setEditable(true);

            if (e.getSource() == cbMeal2) reg2.setSelected(true);

            Upsize2 =  up2.isSelected() ? 10 : 0;
            meal2 = cbMeal2.isSelected() ? 40 : 0;
        } else {
            Reset(txtQty2, txtTl2, reg2, up2,rbgroup2);
        }

        if(cbMeal3.isSelected()){
            for(JTextField txtEnable : new JTextField[]{txtQty3,txtTl3}){
                txtEnable.setEnabled(true);
            }

            for(JRadioButton radioUnable : new JRadioButton[]{reg3, up3}){
                radioUnable.setEnabled(true);
            }

            txtQty3.setEditable(true);
            if (e.getSource() == cbMeal3) reg3.setSelected(true);

            Upsize3 =  up3.isSelected() ? 10 : 0;
            meal3 = cbMeal3.isSelected() ? 50 : 0;

        } else {
            Reset(txtQty3, txtTl3, reg3, up3,rbgroup3);
        }

    }

    private int Compute(int q, int u, int m){
        return (u+m * q);
    }

    private int getQty (JTextField txtValidation){
        String txt = txtValidation.getText().trim();
        boolean hasText = !(txt.isEmpty());
        int Q = 0;
        if(!hasText)
            JOptionPane.showMessageDialog(this, "Please enter a value", "Message", JOptionPane.WARNING_MESSAGE);
        else
            Q = Integer.parseInt(txt);

        return Q;
    }

    private void Reset(JTextField t1, JTextField t2, JRadioButton r, JRadioButton u,ButtonGroup b){
        for (JTextField txtSetting : new JTextField[]{t1,t2}){
            txtSetting.setText("");
            txtSetting.setEditable(false);
            txtSetting.setEnabled(false);
        }

        for(JRadioButton radioSetting : new JRadioButton[]{r, u}){
            radioSetting.setSelected(false);
            radioSetting.setEnabled(false);
        }

        b.clearSelection();
    }

    private void Clear() {
        cbMeal1.setSelected(false);
        cbMeal2.setSelected(false);
        cbMeal3.setSelected(false);

        txtAD1.setText("");

        Qty1 = Qty2 = Qty3 = 0;
        meal1 = meal2 = meal3 = 0;
        Upsize1 = Upsize2 = Upsize3 = 0;
        total1 = total2 = total3 = amountDue = 0;
    }

    public static void main(String[] args){
        order o = new order();
        o.setVisible(true);
        o.setSize(560,200);
        o.setLocationRelativeTo(null);
        o.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
