import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Q31_StudentForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Registration Form");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 2, 10, 10));
        JLabel lblName = new JLabel("Name:");
        JTextField txtName = new JTextField();
        JLabel lblRoll = new JLabel("Roll No:");
        JTextField txtRoll = new JTextField();
        JLabel lblGender = new JLabel("Gender:");
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup genderGroup = new ButtonGroup();
        JRadioButton rbMale = new JRadioButton("Male");
        JRadioButton rbFemale = new JRadioButton("Female");
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        genderPanel.add(rbMale);
        genderPanel.add(rbFemale);
        JButton btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "Not selected";
                JOptionPane.showMessageDialog(frame,
                    "Name: " + txtName.getText() + "\nRoll No: " + txtRoll.getText() + "\nGender: " + gender,
                    "Student Details", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        frame.add(lblName); frame.add(txtName);
        frame.add(lblRoll); frame.add(txtRoll);
        frame.add(lblGender); frame.add(genderPanel);
        frame.add(new JLabel()); frame.add(btnSubmit);
        frame.setVisible(true);
    }
}
