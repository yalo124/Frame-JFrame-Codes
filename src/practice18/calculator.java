package practice18;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class calculator extends JFrame implements ItemListener {
    String[] labels = {"7","8","9","/", "4","5","6","x", "1","2","3","-", "0","=","Clear","+"};
    JButton[] btn = new JButton[labels.length];

    JTextArea value1 = new JTextArea(5, 5),
            value2 = new JTextArea(5, 5),
            operator = new JTextArea(5, 5);

    calculator()
    {
        setLayout(new BorderLayout(5, 5));

        JPanel display = new JPanel(new GridLayout(1, 3, 5, 5));
        value1.setEditable(false);
        value2.setEditable(false);
        operator.setEditable(false);
        display.add(value1);
        display.add(operator);
        display.add(value2);
        add(display, BorderLayout.NORTH);

        JPanel pad = new JPanel(new GridLayout(4, 4, 5, 5));
        for (int i = 0; i < labels.length; i++)
        {
            btn[i] = new JButton(labels[i]);
            btn[i].addItemListener(this);
            pad.add(btn[i]);
        }
        add(pad, BorderLayout.CENTER);

    }

    public void itemStateChanged(ItemEvent e){

        String area = value1.getText();

        for (int i = 0; i < labels.length; i++)
        {
            if(!(area.isEmpty())){
                value1.append(labels[i]);
            } else {
                value2.append(labels[i]);
            }
        }
    }


    public static void main(String[] args){
        calculator c = new calculator();
        c.setVisible(true);
        c.setSize(500,500);
    }
}
