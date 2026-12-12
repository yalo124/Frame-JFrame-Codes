package practice2;
import java.awt.*;
import java.awt.event.*;

public class DisplayClearDemo extends Frame implements ActionListener
{
    Label lblName = new Label("Enter your name: ");

    TextField txt1 = new TextField(15);
    TextField txt2 = new TextField("Sample Frame");
    TextField txt3 = new TextField("Sample Frame size 25", 25);
    TextField txt4 = new TextField();

    Button btnDisplay = new Button("Display");
    Button btnClear = new Button("Clear");
    Button btnNoLabel = new Button();

    DisplayClearDemo()
    {
        setLayout(new FlowLayout());
        add(lblName);

        add(txt1);   add(txt2);      add(txt3);   add(txt4);

        add(btnDisplay);    add(btnClear);  add(btnNoLabel);

        txt2.setEnabled(false);
        txt3.setEditable(false);
        txt1.setEchoChar('*');
        btnNoLabel.setEnabled(false);

        btnDisplay.addActionListener(this);
        btnClear.addActionListener(this);
        btnNoLabel.addActionListener(this);

        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == btnDisplay)
        {
            String name = txt1.getText();
            String age = askAge();

            if (age != null && age.length() > 0)
            {
                txt2.setText("Hello " + name);
                txt3.setText("You are " + age + " years old");
                txt4.setText("welcome to java");
                btnNoLabel.setLabel(name);
                btnNoLabel.setEnabled(true);
                validate();
            }
        }
        else if (e.getSource() == btnClear)
        {
            if (confirmClear())
            {
                txt1.setText("");
                txt2.setText("");
                txt3.setText("");
                btnDisplay.setEnabled(true);
                btnNoLabel.setEnabled(true);
            }
        }
        else if (e.getSource() == btnNoLabel)
        {

            btnNoLabel.setLabel("");
            txt1.setText("");
            txt2.setText("");
            txt3.setText("");
            txt4.setText("");
            validate();
        }
    }


    private String askAge()
    {
        final Dialog dlg = new Dialog(this, "Age", true);
        final TextField txtAge = new TextField(10);
        final String[] result = new String[1];
        Button btnOk = new Button("OK");

        dlg.setLayout(new FlowLayout());
        dlg.add(new Label("Enter age: "));
        dlg.add(txtAge);
        dlg.add(btnOk);

        btnOk.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ev)
            {
                result[0] = txtAge.getText().trim();
                dlg.dispose();
            }
        });
        dlg.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent ev) { dlg.dispose(); }
        });

        dlg.setSize(250, 120);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
        return result[0];
    }

    private boolean confirmClear()
    {
        final Dialog dlg = new Dialog(this, "Confirm", true);
        final boolean[] yes = new boolean[1];
        Button btnYes = new Button("Yes");
        Button btnNo = new Button("No");

        dlg.setLayout(new FlowLayout());
        dlg.add(new Label("Are you sure you want to clear?"));
        dlg.add(btnYes);
        dlg.add(btnNo);

        btnYes.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ev) { yes[0] = true; dlg.dispose(); }
        });
        btnNo.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent ev) { dlg.dispose(); }
        });
        dlg.addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent ev) { dlg.dispose(); }
        });

        dlg.setSize(300, 120);
        dlg.setLocationRelativeTo(this);
        dlg.setVisible(true);
        return yes[0];
    }

    public static void main(String args[])
    {
        DisplayClearDemo dc = new DisplayClearDemo();
        dc.setSize(300,250);
        dc.setVisible(true);
    }

}