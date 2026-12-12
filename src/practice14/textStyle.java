package practice14;
import java.awt.*;
import java.awt.event.*;

public class textStyle extends Frame implements ActionListener{
    String word = "Java is fun";

    Checkbox cbBold = new Checkbox("Bold");
    Checkbox cbItalic = new Checkbox("Italic");

    CheckboxGroup cbFonts = new CheckboxGroup();
    Checkbox cbSerif = new Checkbox("Serif", cbFonts, false);
    Checkbox cbSansSerif = new Checkbox("SansSerif", cbFonts, true);   // default
    Checkbox cbMono = new Checkbox("Monospaced", cbFonts, false);

    CheckboxGroup cbColor = new CheckboxGroup();
    Checkbox cbRed = new Checkbox("Red", cbColor, false);
    Checkbox cbBlack = new Checkbox("Black", cbColor, true);           // default
    Checkbox cbBlue = new Checkbox("Blue", cbColor, false);

    Button btnDisplay = new Button("Display");
    Button btnReset = new Button("Reset");

    TextField txtDisplay = new TextField();

    textStyle(){
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 14));
        txtDisplay.setText(word);

        btnDisplay.addActionListener(this);
        btnReset.addActionListener(this);

        Panel row1 = new Panel();
        row1.add(cbSerif);
        row1.add(cbSansSerif);
        row1.add(cbMono);

        Panel row2 = new Panel();
        row2.add(cbRed);
        row2.add(cbBlack);
        row2.add(cbBlue);

        add(cbBold);
        add(cbItalic);
        add(row1);
        add(row2);
        add(txtDisplay);
        add(btnDisplay);
        add(btnReset);



        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnDisplay){
            String color = cbColor.getSelectedCheckbox().getLabel();
            String fonts = cbFonts.getSelectedCheckbox().getLabel();

            Color col = Color.BLACK;
            switch(color){
                case "Red" -> col = Color.RED;
                case "Black" -> col = Color.BLACK;
                case "Blue" -> col = Color.BLUE;
            }

            String fontname = "";
            switch (fonts){
                case "Serif" -> fontname = Font.SERIF;
                case "SansSerif" -> fontname = Font.SANS_SERIF;
                case "Monospaced" -> fontname = Font.MONOSPACED;
            }

            int style = Font.PLAIN;
            if(cbBold.getState()) style += Font.BOLD;
            if(cbItalic.getState()) style += Font.ITALIC;

            txtDisplay.setFont(new Font(fontname, style, 13));
            txtDisplay.setForeground(col);
        }

        if(e.getSource() == btnReset){
            cbBold.setState(false);
            cbItalic.setState(false);
            cbFonts.setSelectedCheckbox(cbSansSerif);
            cbColor.setSelectedCheckbox(cbBlack);
            txtDisplay.setForeground(Color.BLACK);
            txtDisplay.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        }
    }

    public static void main(String[] args) {
        textStyle t = new textStyle();
        t.setVisible(true);
        t.setSize(500,500);
        t.setLocationRelativeTo(null);
    }
}