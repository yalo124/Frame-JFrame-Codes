package practice16;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class notepad extends JFrame implements ActionListener {
    JTextArea mainArea = new JTextArea(8,40);
    JTextField tf = new JTextField(20);
    JButton ADDbtn = new JButton("Add"),
            ClearBtn = new JButton("Clear");


    notepad(){
        setLayout(new FlowLayout());

        for (JButton jb : new JButton[]{ADDbtn, ClearBtn}){
            add(jb);
        }
        add(mainArea);
        add(tf);
        add(ADDbtn);
        ADDbtn.addActionListener(this);
        ClearBtn.addActionListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == ADDbtn){
            addText(tf);
        }

        if(e.getSource() == ClearBtn){
            Clear();
        }
    }

    private void addText(JTextField add){
        if(!add.getText().trim().isEmpty()){
            mainArea.append(add.getText().trim() + "\n");
            add.setText("");
        }
    }

    private void Clear(){
        int ans = JOptionPane.showConfirmDialog(this, "Are you sure?", "Message", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if(ans == JOptionPane.YES_OPTION){
            mainArea.setText("");
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
            notepad n = new notepad();
            n.setSize(500,500);
            n.setVisible(true);

        });
    }
}
