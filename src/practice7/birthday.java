package practice7;
import java.awt.event.*;
import java.awt.*;
import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.Year;

public class birthday extends Frame implements ActionListener {
    Label lbltitle = new Label("What's your Birthday?");
    Label lblmonth = new Label("Month:");
    Label lblday = new Label("Day:");
    Label lblyear = new Label("Year");
    Label lblformat = new Label("MM / DD / YYYY:");
    Label lblage = new Label("Age:");

    TextField txtday = new TextField(null, 4);
    TextField txtYear = new TextField(null, 6);
    TextField txtFormat = new TextField(null, 17);
    TextField txtage = new TextField(null, 4);
    Font font = new Font("Arial", Font.BOLD, 15);

    Button btnOk = new Button("Ok");
    Choice ch = new Choice();
    String[] months = {"", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October","November", "December"};
    birthday(){
        setLayout(new FlowLayout());
        for(String i : months){
            ch.add(i);
        }

        btnOk.addActionListener(this);
        btnOk.setPreferredSize(new Dimension(80, 20));
        txtFormat.setEditable(false);
        txtage.setEditable(false);
        lbltitle.setFont(font);

        Panel row1 = new Panel();
        row1.add(lblmonth); row1.add(ch); row1.add(lblday); row1.add(txtday); row1.add(lblyear); row1.add(txtYear);

        Panel row2 = new Panel();
        row2.add(lblformat); row2.add(txtFormat); row2.add(lblage); row2.add(txtage);

        Panel row3 = new Panel();
        row3.add(btnOk);

        add(lbltitle);
        add(row1);
        add(row2);
        add(row3);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnOk){
            String month = ch.getSelectedItem();

            try {
                String day = txtday.getText().trim();
                String year = txtYear.getText().trim();
                int numDay = Integer.parseInt(txtday.getText().trim());
                int numYear = Integer.parseInt(txtYear.getText().trim());

                if(!day.matches("[1-9][0-9]*") || !year.matches("[1-9][0-9]*")){
                    throw new Exception("Invalid input! Numbers only");
                }

                if (month.equals("")) {
                    throw new Exception("No month selected!");
                }

                if(numDay > 31){
                    throw new Exception("Out of bounds day!");
                }

                if(numYear > Year.now().getValue()){
                    throw new Exception("Out of bounds year!");
                }

                txtFormat.setText(month + " " + day + " " + year);

                int yearInput = Integer.parseInt(year);
                int monthInput = ch.getSelectedIndex();
                int daysInput = Integer.parseInt(day);

                LocalDate birth = LocalDate.of(yearInput, monthInput, daysInput);

                int age = Period.between(birth, LocalDate.now()).getYears();

                txtage.setText("" + age);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }

    public static void main(String[] args){
        birthday bd = new birthday();
        bd.setLocationRelativeTo(null);
        bd.setSize(500, 300);
        bd.setResizable(false);
        bd.setVisible(true);
    }
}
