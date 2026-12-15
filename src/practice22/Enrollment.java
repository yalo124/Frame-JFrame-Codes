package practice22;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Enrollment extends JFrame implements ItemListener, ActionListener {
    JTextField txtStudentname = new JTextField(20);

    JComboBox<String> cbCollege = new JComboBox<>(new String[]{"","CCIS", "CE", "CBA"}),
                    cbProgram = new JComboBox<>(new String[]{"--Select Program"}),
                    cbYear = new JComboBox<>(new String[]{"","1st", "2nd", "3rd", "4th"}),
                    cbSection = new JComboBox<>(new String[]{"","Section 1", "Section 2", "Section 3", "Other"});

    JCheckBox chProgramming  = new JCheckBox("Programming (3 units)", false),
                chDiscrete = new JCheckBox("Discrete Math (3 units)", false),
            chCommunication = new JCheckBox("Communication (3 units)", false),
            chPE = new JCheckBox("PE (2 units)", false);

    JRadioButton rbFullPayment = new JRadioButton("Full Payment", false),
                rbInstallment = new JRadioButton("Installment", false);

    ButtonGroup btngrp = new ButtonGroup();

    JTextArea txtSummary = new JTextArea(11,30);

    JButton btnCompute = new JButton("Compute");

    String[] arrayCCIS = {"BSCS", "BSIT"},
            arrayCE = {"BSCE", "BSEE"},
            arrayCBA = {"BSA", "BSBA"};


    int Unit = 400;



    Enrollment(){
        setLayout(new FlowLayout());

        btngrp.add(rbFullPayment);
        btngrp.add(rbInstallment);

        cbCollege.addItemListener(this);
        cbSection.addItemListener(this);
        btnCompute.addActionListener(this);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(txtStudentname);
        add(cbCollege);
        add(cbProgram);
        add(cbYear);
        add(cbSection);
        add(chProgramming);
        add(chDiscrete);
        add(chCommunication);
        add(chPE);
        add(rbFullPayment);
        add(rbInstallment);
        add(btnCompute);
        add(txtSummary);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() != btnCompute) return;

        int[] miscFees = {1000, 1200, 1500, 2000};
        int units = 0, labFee = 0;
        StringBuilder subjects = new StringBuilder();

        if (chProgramming.isSelected())   { units += 3; labFee = 1000; subjects.append("\nProgramming\n"); }
        if (chDiscrete.isSelected())      { units += 3; subjects.append("\nDiscrete Math\n"); }
        if (chCommunication.isSelected()) { units += 3; subjects.append("\nCommunication\n"); }
        if (chPE.isSelected())            { units += 2; subjects.append("\nPE\n"); }

        if (txtStudentname.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please input name!");
            return;
        }
        if (cbProgram.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Please select a program!");
            return;
        }
        if (units == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one subject!");
            return;
        }
        if (!rbFullPayment.isSelected() && !rbInstallment.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select a payment mode!");
            return;
        }


        int subtotal = units * Unit + labFee + miscFees[cbYear.getSelectedIndex()];
        String mode;
        double amountDue;
        if (rbFullPayment.isSelected()) {
            mode = "Full Payment (5% off)";
            amountDue = subtotal * 0.95;
        } else {
            mode = "Installment (3 payments)";
            amountDue = subtotal / 3.0;
        }

        txtSummary.setText(
                "Name: " + txtStudentname.getText().trim() + "\n" +
                        "Program: " + cbProgram.getSelectedItem() + "\n" +
                        "Year Level: " + cbYear.getSelectedItem() + "\n" +
                        "Section: " + cbSection.getSelectedItem() + "\n" +
                        "Subjects: " + subjects + "\n" +
                        "Payment Mode: " + mode + "\n" +
                        "Sub Total: " + subtotal + "\n" +
                        (rbInstallment.isSelected() ? "Each Payment: " : "Amount Due: ")
                        + String.format("%.2f", amountDue) + "\n");
    }


    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() != ItemEvent.SELECTED) return;

        if (e.getSource() == cbCollege) {
            cbProgram.removeAllItems();
            cbProgram.addItem("--Select Program");
            String[] programs;
            switch (cbCollege.getSelectedItem().toString()) {
                case "CCIS": programs = arrayCCIS; break;
                case "CE":   programs = arrayCE;   break;
                case "CBA":  programs = arrayCBA;  break;
                default:     programs = new String[0];
            }
            for (String p : programs) cbProgram.addItem(p);
        }
        else if (e.getSource() == cbSection
                && cbSection.getSelectedItem().toString().equals("Other")) {
            String input = JOptionPane.showInputDialog(this, "Input Your Section");
            if (input != null && !input.trim().isEmpty()) {
                cbSection.insertItemAt(input.trim(), cbSection.getItemCount() - 1);
                cbSection.setSelectedIndex(cbSection.getItemCount() - 2);
            } else {
                cbSection.setSelectedIndex(0);
            }
        }
    }



    public static void main(String[] args) {
        Enrollment e = new Enrollment();
        e.setSize(600,600);
        e.setVisible(true);
        e.setLocationRelativeTo(null);
    }
}
