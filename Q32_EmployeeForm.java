import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Q32_EmployeeForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Employee Details Form");
        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(7, 2, 10, 10));
        JTextField txtName = new JTextField();
        JTextField txtID = new JTextField();
        JTextField txtDept = new JTextField();
        JPanel shiftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup shiftGroup = new ButtonGroup();
        JRadioButton rbMorning = new JRadioButton("Morning");
        JRadioButton rbEvening = new JRadioButton("Evening");
        JRadioButton rbNight = new JRadioButton("Night");
        shiftGroup.add(rbMorning); shiftGroup.add(rbEvening); shiftGroup.add(rbNight);
        shiftPanel.add(rbMorning); shiftPanel.add(rbEvening); shiftPanel.add(rbNight);
        JTextArea txtAddress = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(txtAddress);
        JButton btnSave = new JButton("Save");
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String shift = rbMorning.isSelected() ? "Morning" : rbEvening.isSelected() ? "Evening" : "Night";
                JOptionPane.showMessageDialog(frame,
                    "Name: " + txtName.getText() + "\nID: " + txtID.getText() +
                    "\nDepartment: " + txtDept.getText() + "\nShift: " + shift +
                    "\nAddress: " + txtAddress.getText(),
                    "Employee Details Saved", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        frame.add(new JLabel("Name:")); frame.add(txtName);
        frame.add(new JLabel("Employee ID:")); frame.add(txtID);
        frame.add(new JLabel("Department:")); frame.add(txtDept);
        frame.add(new JLabel("Shift:")); frame.add(shiftPanel);
        frame.add(new JLabel("Address:")); frame.add(scrollPane);
        frame.add(new JLabel()); frame.add(btnSave);
        frame.setVisible(true);
    }
}
