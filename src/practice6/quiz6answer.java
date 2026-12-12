package practice6;
import java.awt.*;
import java.awt.event.*;

public class quiz6answer extends Frame {
    CheckboxGroup cbg = new CheckboxGroup();
    Checkbox check2 = new Checkbox("Rice without Toppings", cbg, false);
    quiz6answer(){

        add(check2);
    }
    public static void main(String[] args){
        quiz6answer q6 = new quiz6answer();
        q6.setSize(300,300);
        q6.setVisible(true);
    }
}
