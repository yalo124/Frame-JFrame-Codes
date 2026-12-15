package practice25;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ReportCard extends JFrame{

    JTextField txtStudentName = new JTextField(30),
                txtProgramming = new JTextField(4),
                txtDiscrete = new JTextField(4),
                txtCommunication = new JTextField(4),
                txtPE = new JTextField(4);

    JLabel lblProg = new JLabel("Programming"),
            lblDiscrete = new JLabel("Discrete Math"),
            lblCom = new JLabel("Communication"),
            lblPE = new JLabel("PE");


    JComboBox<Integer> cbProgUnits = new JComboBox<>(),
                        cbDisUnits = new JComboBox<>(),
                        cbComUnits = new JComboBox<>(),
                        cbPEUnits = new JComboBox<>();

    JComboBox<String> Semester = new JComboBox<>(new String[]{"","1st", "2nd", "Summer"});

    JButton btnCompute = new JButton("Compute"),
            btnClear = new JButton("Clear");

    JTextArea report = new JTextArea(7,10);

    int progGrade = 0, DiscreteGrade = 0, ComGrade = 0, PEgrade = 0;
    int progUnits, DiscreteUnits, ComUnits, PEUnits;

    String[] Remarks = new String[]{"Excellent", "Very Good", "Passed", "Failed"};
    String[] Standing = new String[]{"PASSED", "FAILED"};
    String failedSubs = "";
    public ReportCard(){
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        for(int i = 1; i<=5; i++){
            cbProgUnits.addItem(i);
            cbDisUnits.addItem(i);
            cbComUnits.addItem(i);
            cbPEUnits.addItem(i);
        }

        btnCompute.addActionListener(e -> Compute());

        JPanel p1 = new JPanel(),
                p2 =new JPanel(),
                p3 = new JPanel(),
                p4 = new JPanel(),
                p5 = new JPanel();

        p1.add(txtStudentName);

        for(Component cP2 : new Component[]{lblProg, txtProgramming, cbProgUnits}){
            p2.add(cP2);
        }

        for(JComponent cP3 : new JComponent[]{lblDiscrete, txtDiscrete, cbDisUnits}){
            p3.add(cP3);
        }

        for(JComponent cP4 : new JComponent[]{lblCom, txtCommunication, cbComUnits}){
            p4.add(cP4);
        }

        for(JComponent cP5 : new JComponent[]{lblPE, txtPE, cbPEUnits}){
            p5.add(cP5);
        }

        add(Semester);
        add(p1);
        add(p2);
        add(p3);
        add(p4);
        add(p5);
        add(btnCompute);
        add(report);


    }


    private void Compute(){
        if(txtStudentName.getText().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please enter a name", "WARNING", JOptionPane.WARNING_MESSAGE);
        }

        try{
            progGrade = Integer.parseInt(txtProgramming.getText().trim());
            DiscreteGrade =Integer.parseInt(txtDiscrete.getText().trim());
            ComGrade=Integer.parseInt(txtCommunication.getText().trim());
            PEgrade= Integer.parseInt(txtPE.getText().trim());
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this, ex.getMessage(), "WARNING", JOptionPane.WARNING_MESSAGE);
        }
        progUnits     = (int) cbProgUnits.getSelectedItem();
        DiscreteUnits = (int) cbDisUnits.getSelectedItem();
        ComUnits      = (int) cbComUnits.getSelectedItem();
        PEUnits       = (int) cbPEUnits.getSelectedItem();

        double average = (double) (progGrade * progUnits + DiscreteGrade * DiscreteUnits + ComGrade * ComUnits + PEgrade * PEUnits) / (progUnits + DiscreteUnits + ComUnits + PEUnits);

        String WordRemark;
        String WordStanding;
        if(average >= 90){
            WordRemark = Remarks[0];
        } else if( average >= 85 && average <=89.99) {
            WordRemark = Remarks[1];
        } else if(average >=75 && average <=84.99){
            WordRemark = Remarks[2];
        } else {
            WordRemark = Remarks[3];
        }

        if(progGrade > 75 && DiscreteGrade > 75 && ComGrade > 75 && PEgrade > 75){
            WordStanding = Standing[0];
        } else {
            WordStanding = Standing[1];
        }

        failedSubs = "";

        if (progGrade < 75) {
            failedSubs += "Programming ";
        }
        if (DiscreteGrade < 75) {
            failedSubs += "Discrete Math ";
        }
        if (ComGrade < 75) {
            failedSubs += "Communication ";
        }
        if (PEgrade < 75) {
            failedSubs += "PE ";
        }

        report.setText("Name: " + txtStudentName.getText() + "\n" +
                        "Semester: " + Semester.getSelectedItem() + "\n" +
                        "Programming: " + progGrade + "\n" +
                        "Discrete Math: " + DiscreteGrade + "\n" +
                        "Communication: " + ComGrade + "\n" +
                        "PE: " + PEgrade + "\n" +
                        "Weighted Grade: " + average + "\n" +
                        "Failed Grades: " +failedSubs + "\n" +
                        "Remarks: " + WordRemark + "\n" +
                        "Standing: " + WordStanding + "\n"
                );
    }

    public static void main(String[] args){
        ReportCard RC = new ReportCard();
        RC.setSize(500,500);
        RC.setVisible(true);
    }
}
