package practice9;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class form extends Frame implements ActionListener, ItemListener{
    Label lblName = new Label("Student Name:"),
            lblUnits = new Label("Units Enrolled:"),
            lblYear = new Label("Year Level:"),
            lblOptions = new Label("Other Fees:"),
            lblGrants = new Label("Scholarship Grants:"),
            lblTotal = new Label("Total Amount:");

    TextField txtName = new TextField(15),
                txtUnits = new TextField(15),
                txtTotal = new TextField(15);

    Choice chYear = new Choice();

    CheckboxGroup cbg = new CheckboxGroup();
    Checkbox ckLab = new Checkbox("Laboratory Fee - P200", false),
            ckRegis= new Checkbox("Registration Card - P50", false),
            ckCata = new Checkbox("Catalyst - P50", false),
            ckCoun = new Checkbox("Student Council - P50", false),
            ckID = new Checkbox("Student ID - P50", false),
            ckMis = new Checkbox("Other Miscellaneous - P100", false),
            ckNon = new Checkbox("Non-Scholar", true, cbg),
            ckFull = new Checkbox("Full Scholar", false, cbg),
            ckPartial = new Checkbox("Partial Scholar", false, cbg);

    Button btnCompute = new Button("COMPUTE"),
            btnClear = new Button("CLEAR");

    String[] year = {"", "1st Year", "2nd Year","3rd Year","4th Year","5th Year"};
    int[] yearFee = {0, 100,200,300,400,500};
    double total =0;
    int Other_Fees = 0;
    form(){
        setLayout(null);
        setTitle("Student Form");

        lblName.setBounds(15, 40, 100, 25);
        lblUnits.setBounds(15, 82, 100, 25);
        lblYear.setBounds(15, 125, 100, 25);
        lblOptions.setBounds(15, 170, 100, 25);
        lblGrants.setBounds(15, 345, 135, 25);
        lblTotal.setBounds(15, 478, 100, 25);

        txtName.setBounds(120, 40, 272, 28);
        txtUnits.setBounds(120, 82, 272, 28);
        chYear.setBounds(120, 125, 272, 28);
        txtTotal.setBounds(120, 478, 272, 28);

        ckLab.setBounds(40, 215, 230, 25);
        ckRegis.setBounds(40, 259, 230, 25);
        ckCata.setBounds(40, 303, 230, 25);
        ckCoun.setBounds(270, 215, 230, 25);
        ckID.setBounds(270, 259, 230, 25);
        ckMis.setBounds(270, 303, 230, 25);

        ckNon.setBounds(160, 345, 160, 25);
        ckFull.setBounds(160, 389, 160, 25);
        ckPartial.setBounds(160, 433, 160, 25);

        btnCompute.setBounds(90, 530, 160, 45);
        btnClear.setBounds(265, 530, 160, 45);

        for(String years : year){
            chYear.add(years);
        }
        txtTotal.setEditable(false);
        for(Button b : new Button[]{btnCompute, btnClear}){
            b.addActionListener(this);
        }

        for(Component c : new Component[]{lblName,lblUnits,lblYear, lblTotal, lblOptions, lblGrants, txtName, txtUnits, txtTotal, chYear, ckCata,ckCoun,ckFull,ckID,ckLab,ckMis,ckNon,ckPartial,ckRegis ,btnCompute, btnClear}){
            add(c);
        }

        for (Checkbox chReset : new Checkbox[]{ckLab,ckRegis, ckCata, ckCoun,ckID, ckMis} ){
            chReset.addItemListener(this);
        }

        addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        try{
            if(e.getSource() == btnCompute){
                String UnitInput = txtUnits.getText().trim();
                String NameInput = txtName.getText().trim();

                if(chYear.getSelectedIndex() == 0){
                    JOptionPane.showMessageDialog(null, "Invalid year level", "Warning", JOptionPane.WARNING_MESSAGE);
                    lblYear.setForeground(Color.RED);
                    total = 0;
                } else {
                    lblYear.setForeground(Color.BLACK);
                }

                if(NameInput.isEmpty()){
                    lblName.setForeground(Color.RED);
                    total = 0;
                } else {
                    lblName.setForeground(Color.BLACK);
                }

                if(UnitInput.isEmpty() ||!(UnitInput.matches("\\d+"))){
                    lblUnits.setForeground(Color.RED);
                    total = 0;
                } else {
                    lblUnits.setForeground(Color.BLACK);
                }

                if(!(UnitInput.isEmpty()) && !(NameInput.isEmpty()) && !(chYear.getSelectedIndex() == 0)){
                    int i = chYear.getSelectedIndex();

                    if(ckNon.getState()){
                        total = (Double.parseDouble(txtUnits.getText().trim()) * 10) + Other_Fees + yearFee[i];
                    } else if (ckPartial.getState()) {
                        total = ((Double.parseDouble(txtUnits.getText().trim()) * 10) + Other_Fees + yearFee[i])/2;
                    } else {
                        total = 0;
                    }
                } else {
                    txtTotal.setText("");
                }
                String s = String.valueOf(total);
                txtTotal.setText(s);

            }

        }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Wrong Units Input", "Warning", JOptionPane.WARNING_MESSAGE);
        } catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Warning", JOptionPane.INFORMATION_MESSAGE);
        }

        if(e.getSource() == btnClear){
            int ans = JOptionPane.showConfirmDialog(null,"Are you sure?","Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if(ans == JOptionPane.YES_OPTION){
                clear();
            }
        }
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        Other_Fees = 0;
        if(ckLab.getState()) Other_Fees += 200;
        if(ckRegis.getState()) Other_Fees += 50;
        if(ckCata.getState()) Other_Fees += 50;
        if(ckCoun.getState()) Other_Fees +=50;
        if(ckID.getState()) Other_Fees += 50;
        if(ckMis.getState()) Other_Fees += 100;
    }

    public void clear(){
        for (Checkbox chReset : new Checkbox[]{ckLab,ckRegis, ckCata, ckCoun,ckID, ckMis} ){
            chReset.setState(false);
        }
        for(TextField txtClear : new TextField[]{txtTotal, txtUnits, txtName}) {
            txtClear.setText("");
        }
        Other_Fees = 0;
        total = 0;
        chYear.select(0);
        ckNon.setState(true);
        lblYear.setForeground(Color.BLACK);
        lblUnits.setForeground(Color.BLACK);
        lblName.setForeground(Color.BLACK);
    }

    public static void main(String[] args){
        form F = new form();
        F.setSize(500,600);
        F.setVisible(true);
        F.setLocationRelativeTo(null);
    }
}