package practice12;
import java.awt.*;
import java.awt.event.*;

public class StudentId extends Frame {

    Label lblstudentProfile = new Label("STUDENT PROFILE"),
            lblName = new Label("Name:"),
            lblCourse = new Label("Course:"),
            lblSchool = new Label("School:");

    TextField txtName = new TextField(),
            txtCourse = new TextField(),
            txtSchool = new TextField();

    Font studentProfile = new Font("SansSerif", Font.BOLD, 18);

    StudentId(){
        setLayout(new FlowLayout());

        txtName.setText("Neil");
        txtName.setEditable(false);
        txtCourse.setEditable(false);
        txtCourse.setText("BS Computer Science");
        txtSchool.setEnabled(false);
        txtSchool.setText("Polytechnic University Of the Philippines");

        lblstudentProfile.setBackground(Color.BLUE);
        lblstudentProfile.setFont(studentProfile);
        lblstudentProfile.setForeground(Color.WHITE);

        add(lblstudentProfile);
        add(lblName); add(txtName);
        add(lblCourse); add(txtCourse);
        add(lblSchool); add(txtSchool);

        addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
    }

    public static void main(String[] args){
        StudentId s = new StudentId();
        s.setSize(300,300);
        s.setVisible(true);
        s.setLocationRelativeTo(null);
    }
}
