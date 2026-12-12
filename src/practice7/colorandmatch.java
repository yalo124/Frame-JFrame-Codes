package practice7;
import java.awt.*;
import java.awt.event.*;

public class colorandmatch extends Frame implements ActionListener {
    Label lblTitle = new Label("Mixing Colors and Fonts");
    Label lblbreak = new Label("\n");

    Checkbox chkRed = new Checkbox("Red");
    Checkbox chkYellow = new Checkbox("Yellow");
    Checkbox chkBold = new Checkbox("Bold");
    Checkbox chkItalic = new Checkbox("Italic");

    Button btnOk = new Button("OK");
    TextField txtResult = new TextField(20);

    colorandmatch() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 14));
        setTitle("Let's Mix the Colors and Fonts");

        lblTitle.setFont(new Font("Arial", Font.BOLD, 13));
        txtResult.setEditable(false);
        txtResult.setBackground(Color.WHITE);
        btnOk.setPreferredSize(new Dimension(160, 28));

        Panel row1 = new Panel();
        row1.add(chkRed);
        row1.add(chkBold);

        Panel row2 = new Panel();
        row2.add(chkYellow);
        row2.add(chkItalic);

        btnOk.addActionListener(this);

         add(lblTitle);
        add(row1);
        add(lblbreak);
        add(row2);
        add(btnOk);
        add(txtResult);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        boolean red = chkRed.getState();
        boolean yellow = chkYellow.getState();
        boolean bold = chkBold.getState();
        boolean italic = chkItalic.getState();

        if (!red && !yellow && !bold && !italic) {
            txtResult.setText("");
            return;
        }

        String colorName = "";
        Color color = Color.BLACK;
        if (red && yellow) {
            colorName = "Orange";
            color = Color.ORANGE;
        } else if (red) {
            colorName = "Red";
            color = Color.RED;
        } else if (yellow) {
            colorName = "Yellow";
            color = Color.YELLOW;
        }

        int style = Font.PLAIN;
        String styleName = "";
        if (bold) {
            style = Font.BOLD;
            styleName += " Bold";
        }
        if (italic) {
            style = Font.ITALIC;
            styleName += " Italic";
        }

        txtResult.setFont(new Font("Arial", style, 14));
        txtResult.setForeground(color);
        txtResult.setText("I'm " + colorName + styleName);
    }

    public static void main(String[] args) {
        colorandmatch cf = new colorandmatch();
        cf.setSize(260, 260);
        cf.setLocationRelativeTo(null);
        cf.setResizable(false);
        cf.setVisible(true);
    }
}
