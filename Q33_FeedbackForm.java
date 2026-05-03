import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Q33_FeedbackForm {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Feedback Form");
        frame.setSize(450, 380);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 2, 10, 10));
        JTextField txtName = new JTextField();
        JPanel ratingPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup ratingGroup = new ButtonGroup();
        JRadioButton rb1 = new JRadioButton("1");
        JRadioButton rb2 = new JRadioButton("2");
        JRadioButton rb3 = new JRadioButton("3");
        JRadioButton rb4 = new JRadioButton("4");
        JRadioButton rb5 = new JRadioButton("5");
        ratingGroup.add(rb1); ratingGroup.add(rb2); ratingGroup.add(rb3);
        ratingGroup.add(rb4); ratingGroup.add(rb5);
        ratingPanel.add(rb1); ratingPanel.add(rb2); ratingPanel.add(rb3);
        ratingPanel.add(rb4); ratingPanel.add(rb5);
        JTextArea txtComments = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(txtComments);
        JButton btnSubmit = new JButton("Submit");
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String rating = rb1.isSelected() ? "1" : rb2.isSelected() ? "2" :
                    rb3.isSelected() ? "3" : rb4.isSelected() ? "4" : "5";
                JOptionPane.showMessageDialog(frame,
                    "Name: " + txtName.getText() + "\nRating: " + rating +
                    "\nComments: " + txtComments.getText(),
                    "Feedback Submitted", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        frame.add(new JLabel("Name:")); frame.add(txtName);
        frame.add(new JLabel("Rating (1-5):")); frame.add(ratingPanel);
        frame.add(new JLabel("Comments:")); frame.add(scrollPane);
        frame.add(new JLabel()); frame.add(btnSubmit);
        frame.setVisible(true);
    }
}
