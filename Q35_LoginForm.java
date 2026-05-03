import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Q35_LoginForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Login Form");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 2, 10, 10));
        JTextField txtUsername = new JTextField();
        JPasswordField txtPassword = new JPasswordField();
        JPanel userTypePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup userTypeGroup = new ButtonGroup();
        JRadioButton rbAdmin = new JRadioButton("Admin");
        JRadioButton rbUser = new JRadioButton("User", true);
        userTypeGroup.add(rbAdmin); userTypeGroup.add(rbUser);
        userTypePanel.add(rbAdmin); userTypePanel.add(rbUser);
        JButton btnLogin = new JButton("Login");
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());
                String userType = rbAdmin.isSelected() ? "Admin" : "User";
                boolean valid = !username.isEmpty() && !password.isEmpty();
                if (valid) {
                    JOptionPane.showMessageDialog(frame,
                        "Login Successful!\nUsername: " + username + "\nUser Type: " + userType,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame,
                        "Login Failed! Please enter username and password.",
                        "Failure", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        frame.add(new JLabel("Username:")); frame.add(txtUsername);
        frame.add(new JLabel("Password:")); frame.add(txtPassword);
        frame.add(new JLabel("User Type:")); frame.add(userTypePanel);
        frame.add(new JLabel()); frame.add(btnLogin);
        frame.setVisible(true);
    }
}
