package gui;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class Login extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel loginPanel;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {
            try {

                Login frame = new Login();
                frame.setVisible(true);

            } catch (Exception e) {

                e.printStackTrace();
            }
        });
    }

    public Login() {

        initializeGUI();
    }

    private void initializeGUI() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        loginPanel = new JPanel();
        loginPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(loginPanel);

        JLabel titleLabel = new JLabel("---Register---");

        JLabel usernameLabel = new JLabel("Username:");

        usernameField = new JTextField();
        usernameField.setColumns(10);

        JLabel passwordLabel = new JLabel("Password:");

        passwordField = new JPasswordField();

        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(new NextButtonListener());

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(new ClearButtonListener());

        GroupLayout loginLayout = new GroupLayout(loginPanel);

        loginLayout.setHorizontalGroup(
                loginLayout.createParallelGroup(Alignment.LEADING)
                        .addGroup(loginLayout.createSequentialGroup()
                                .addGroup(loginLayout.createParallelGroup(Alignment.LEADING)
                                        .addGroup(loginLayout.createSequentialGroup()
                                                .addGap(166)
                                                .addComponent(titleLabel))
                                        .addGroup(loginLayout.createSequentialGroup()
                                                .addGap(52)
                                                .addGroup(loginLayout.createParallelGroup(Alignment.LEADING)
                                                        .addComponent(passwordLabel)
                                                        .addComponent(usernameLabel))
                                                .addPreferredGap(ComponentPlacement.RELATED)
                                                .addGroup(loginLayout.createParallelGroup(Alignment.LEADING, false)
                                                        .addComponent(usernameField,
                                                                GroupLayout.PREFERRED_SIZE,
                                                                180,
                                                                GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(passwordField)
                                                        .addGroup(Alignment.TRAILING,
                                                                loginLayout.createSequentialGroup()
                                                                        .addComponent(clearButton)
                                                                        .addPreferredGap(ComponentPlacement.RELATED)
                                                                        .addComponent(nextButton)))))
                                .addContainerGap(132, Short.MAX_VALUE))
        );

        loginLayout.setVerticalGroup(
                loginLayout.createParallelGroup(Alignment.LEADING)
                        .addGroup(loginLayout.createSequentialGroup()
                                .addComponent(titleLabel)
                                .addGap(18)
                                .addGroup(loginLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(usernameLabel)
                                        .addComponent(usernameField,
                                                GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.PREFERRED_SIZE))
                                .addGap(18)
                                .addGroup(loginLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(passwordLabel)
                                        .addComponent(passwordField,
                                                GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(ComponentPlacement.UNRELATED)
                                .addGroup(loginLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(nextButton)
                                        .addComponent(clearButton))
                                .addContainerGap(110, Short.MAX_VALUE))
        );

        loginPanel.setLayout(loginLayout);
    }

    /*
     * BUSINESS LOGIC METHODS
     * These methods will be tested using JUnit.
     */

    public void validateLogin(String username, String password) throws Exception {

        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {

            throw new Exception("Username or Password is empty!");
        }
    }

    public boolean isLoginValid(String username, String password) {

        try {

            validateLogin(username, password);
            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public void clearFields() {

        usernameField.setText("");
        passwordField.setText("");
    }

    /*
     * EVENT HANDLERS
     */

    private class NextButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            try {

                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                validateLogin(username, password);

                Patient frame = new Patient();
                frame.setVisible(true);

                dispose();

            } catch (Exception exception) {

                JOptionPane.showMessageDialog(
                        Login.this,
                        exception.getMessage()
                );
            }
        }
    }

    private class ClearButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            clearFields();
        }
    }
}