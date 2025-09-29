import javax.swing.*;

public class GUIExample {
    public static void main(String[] args) {
        JFrame answer=new JFrame();

        JButton button=new JButton("Hello");
        button.setBounds(140,100,200,60) ;

        answer.add(button);//adding button inJFrame

        answer.setSize(500,500);
        answer.setLayout(null);
        answer.setVisible(true);
    }
}
