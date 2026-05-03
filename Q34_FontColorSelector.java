import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Q34_FontColorSelector {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Font and Color Selector");
        frame.setSize(500, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        JPanel topPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JTextField txtInput = new JTextField("Type text here...");
        JPanel fontPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup fontGroup = new ButtonGroup();
        JRadioButton rbBold = new JRadioButton("Bold");
        JRadioButton rbItalic = new JRadioButton("Italic");
        JRadioButton rbNormal = new JRadioButton("Normal", true);
        fontGroup.add(rbBold); fontGroup.add(rbItalic); fontGroup.add(rbNormal);
        fontPanel.add(rbBold); fontPanel.add(rbItalic); fontPanel.add(rbNormal);
        JPanel colorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRed = new JButton("Red");
        JButton btnBlue = new JButton("Blue");
        JButton btnGreen = new JButton("Green");
        colorPanel.add(btnRed); colorPanel.add(btnBlue); colorPanel.add(btnGreen);
        JLabel lblDisplay = new JLabel("Display text will appear here.", JLabel.CENTER);
        lblDisplay.setFont(new Font("Arial", Font.PLAIN, 18));
        topPanel.add(new JLabel("Enter Text:")); topPanel.add(txtInput);
        topPanel.add(new JLabel("Font Style:")); topPanel.add(fontPanel);
        topPanel.add(new JLabel("Color:")); topPanel.add(colorPanel);
        ActionListener colorAction = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblDisplay.setText(txtInput.getText());
                int style = rbBold.isSelected() ? Font.BOLD : rbItalic.isSelected() ? Font.ITALIC : Font.PLAIN;
                lblDisplay.setFont(new Font("Arial", style, 18));
                if (e.getSource() == btnRed) lblDisplay.setForeground(Color.RED);
                else if (e.getSource() == btnBlue) lblDisplay.setForeground(Color.BLUE);
                else lblDisplay.setForeground(Color.GREEN);
            }
        };
        btnRed.addActionListener(colorAction);
        btnBlue.addActionListener(colorAction);
        btnGreen.addActionListener(colorAction);
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(lblDisplay, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
