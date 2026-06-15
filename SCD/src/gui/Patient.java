package gui;

import java.awt.EventQueue;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;

public class Patient extends JFrame {

    private static final long serialVersionUID = 1L;

    boolean patientRegistered = false;

    String patientIdValue;
    String patientNameValue;
    String patientAgeValue;
    String patientPhoneNumber;

    private JPanel patientPanel;
    private JTextField patientIdField;
    private JTextField patientNameField;
    private JTextField ageField;
    private JTextField phoneField;

    JTextArea detailsTextArea;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Patient frame = new Patient();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Patient() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 842, 335);

        patientPanel = new JPanel();
        patientPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(patientPanel);

        JLabel hiddenLabel = new JLabel("New label");

        JLabel titleLabel = new JLabel(" MedAlerto Patient Registration");

        JLabel patientIdLabel = new JLabel("Patient ID:");

        patientIdField = new JTextField();
        patientIdField.setColumns(10);

        JLabel patientNameLabel = new JLabel("Patient Name:");

        patientNameField = new JTextField();
        patientNameField.setColumns(10);

        JLabel ageLabel = new JLabel("Age:");

        ageField = new JTextField();
        ageField.setColumns(10);

        JLabel phoneLabel = new JLabel("Phone Number:");

        phoneField = new JTextField();
        phoneField.setColumns(10);

        JButton registerButton = new JButton("Register");

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    registerPatient(
                            patientIdField.getText(),
                            patientNameField.getText(),
                            ageField.getText(),
                            phoneField.getText()
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "Patient Registered Successfully!"
                    );

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Patient ID,Phone number and Age must contain numbers only!"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage()
                    );
                }
            }
        });

        JButton clearButton = new JButton("Clear");

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        JButton appointmentButton = new JButton("Appointments");

        appointmentButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (!patientRegistered) {

                    JOptionPane.showMessageDialog(
                            Patient.this,
                            "Please register the patient first!"
                    );

                    return;
                }

                Appointment frame = new Appointment(
                        patientIdValue,
                        patientNameValue,
                        patientPhoneNumber
                );

                frame.setVisible(true);

                dispose();
            }
        });

        JScrollPane detailsScrollPane = new JScrollPane();

        GroupLayout patientLayout = new GroupLayout(patientPanel);

        patientLayout.setHorizontalGroup(
                patientLayout.createParallelGroup(Alignment.LEADING)
                        .addGroup(patientLayout.createSequentialGroup()
                                .addGroup(patientLayout.createParallelGroup(Alignment.LEADING)
                                        .addComponent(hiddenLabel, GroupLayout.PREFERRED_SIZE, 0, GroupLayout.PREFERRED_SIZE)
                                        .addGroup(patientLayout.createSequentialGroup()
                                                .addGap(150)
                                                .addGroup(patientLayout.createParallelGroup(Alignment.LEADING)
                                                        .addGroup(patientLayout.createSequentialGroup()
                                                                .addGroup(patientLayout.createParallelGroup(Alignment.LEADING)
                                                                        .addComponent(patientNameLabel)
                                                                        .addComponent(phoneLabel)
                                                                        .addComponent(patientIdLabel)
                                                                        .addComponent(ageLabel))
                                                                .addPreferredGap(ComponentPlacement.RELATED)
                                                                .addGroup(patientLayout.createParallelGroup(Alignment.LEADING)
                                                                        .addComponent(phoneField, GroupLayout.DEFAULT_SIZE, 216, Short.MAX_VALUE)
                                                                        .addComponent(patientIdField, GroupLayout.DEFAULT_SIZE, 216, Short.MAX_VALUE)
                                                                        .addComponent(ageField, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 216, Short.MAX_VALUE)
                                                                        .addComponent(patientNameField, Alignment.TRAILING)))
                                                        .addGroup(patientLayout.createSequentialGroup()
                                                                .addComponent(titleLabel)
                                                                .addPreferredGap(ComponentPlacement.RELATED))
                                                        .addGroup(patientLayout.createSequentialGroup()
                                                                .addComponent(registerButton)
                                                                .addGap(17)
                                                                .addComponent(clearButton)
                                                                .addGap(18)
                                                                .addComponent(appointmentButton)
                                                                .addGap(26))
                                                        .addComponent(detailsScrollPane, GroupLayout.PREFERRED_SIZE, 427, GroupLayout.PREFERRED_SIZE))))
                                .addContainerGap(255, GroupLayout.PREFERRED_SIZE))
        );

        patientLayout.setVerticalGroup(
                patientLayout.createParallelGroup(Alignment.LEADING)
                        .addGroup(patientLayout.createSequentialGroup()
                                .addComponent(hiddenLabel, GroupLayout.PREFERRED_SIZE, 0, GroupLayout.PREFERRED_SIZE)
                                .addGap(13)
                                .addComponent(titleLabel, GroupLayout.PREFERRED_SIZE, 37, GroupLayout.PREFERRED_SIZE)
                                .addGap(18)
                                .addGroup(patientLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(patientIdLabel)
                                        .addComponent(patientIdField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                                .addGap(18)
                                .addGroup(patientLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(patientNameLabel)
                                        .addComponent(patientNameField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                                .addGap(18)
                                .addGroup(patientLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(ageField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                        .addComponent(ageLabel))
                                .addGap(23)
                                .addGroup(patientLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(phoneLabel)
                                        .addComponent(phoneField, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                                .addGap(28)
                                .addGroup(patientLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(registerButton)
                                        .addComponent(clearButton)
                                        .addComponent(appointmentButton))
                                .addPreferredGap(ComponentPlacement.UNRELATED)
                                .addComponent(detailsScrollPane, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
                                .addGap(10))
        );

        JLabel detailsLabel = new JLabel("----Details----");

        detailsScrollPane.setColumnHeaderView(detailsLabel);

        detailsTextArea = new JTextArea(
                "----Registered Patients----\n" +
                "Patient Name: \n" +
                "Patient Id: \n" +
                "Patient Age: \n" +
                "Patient Phone Number: "
        );

        detailsScrollPane.setViewportView(detailsTextArea);

        patientPanel.setLayout(patientLayout);
    }

    public void registerPatient(
            String patientId,
            String patientName,
            String patientAge,
            String patientPhone)
            throws Exception {

        validatePatientData(
                patientId,
                patientName,
                patientAge,
                patientPhone
        );

        patientIdValue = patientId;
        patientNameValue = patientName;
        patientAgeValue = patientAge;
        patientPhoneNumber = patientPhone;

        detailsTextArea.setText(
                "----Registered Patients----\n" +
                "Patient Name: " + patientNameValue +
                "\nPatient Id: " + patientIdValue +
                "\nPatient Age: " + patientAgeValue +
                "\nPatient Phone Number: " + patientPhoneNumber
        );

        patientRegistered = true;
    }

    public void validatePatientData(
            String patientId,
            String patientName,
            String patientAge,
            String patientPhone)
            throws Exception {

        if (patientId.trim().isEmpty()
                || patientName.trim().isEmpty()
                || patientAge.trim().isEmpty()
                || patientPhone.trim().isEmpty()) {

            throw new Exception("All fields are required!");
        }

        Integer.parseInt(patientId);
        Integer.parseInt(patientAge);
        Integer.parseInt(patientPhone);
    }

    public void clearFields() {

        patientIdField.setText("");
        patientNameField.setText("");
        ageField.setText("");
        phoneField.setText("");

        detailsTextArea.setText(
                "----Registered Patients----\n" +
                "Patient Name: \n" +
                "Patient Id: \n" +
                "Patient Age: \n" +
                "Patient Phone Number: "
        );
    }

    public boolean isPatientRegistered() {
        return patientRegistered;
    }

    public String getPatientIdValue() {
        return patientIdValue;
    }

    public String getPatientNameValue() {
        return patientNameValue;
    }

    public String getPatientAgeValue() {
        return patientAgeValue;
    }

    public String getPatientPhoneNumber() {
        return patientPhoneNumber;
    }
}