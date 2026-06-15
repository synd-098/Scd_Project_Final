package gui;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.GroupLayout.Alignment;
import javax.swing.border.EmptyBorder;

public class Appointment extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel appointmentPanel;
    private JTextField appointmentIdField;
    private JTextField patientIdField;
    private JTextField appointmentDateField;

    private JTextArea appointmentDetailsArea;
    private JComboBox<String> monthComboBox;
    private JCheckBox doctorAliCheckBox;
    private JCheckBox doctorAhmedCheckBox;
    private ButtonGroup doctorGroup;

    private String patientIdValue;
    private String patientNameValue;
    private String patientPhoneValue;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Appointment frame = new Appointment("", "", "");
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Appointment(String patientIdValue,
                       String patientNameValue,
                       String patientPhoneValue) {

        this.patientIdValue = patientIdValue;
        this.patientNameValue = patientNameValue;
        this.patientPhoneValue = patientPhoneValue;

        initializeGUI();
    }

    private void initializeGUI() {

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 637, 444);

        appointmentPanel = new JPanel();
        appointmentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(appointmentPanel);

        JLabel appointmentIdLabel = new JLabel("Appointment ID:");

        appointmentIdField = new JTextField();
        appointmentIdField.setColumns(10);

        JLabel patientIdLabel = new JLabel("Patient ID:");

        patientIdField = new JTextField();
        patientIdField.setColumns(10);
        patientIdField.setText(patientIdValue);
        patientIdField.setEditable(false);

        JLabel doctorSelectionLabel = new JLabel("Select Preferred Doctor:");

        JLabel appointmentDateLabel = new JLabel("Date:");

        appointmentDateField = new JTextField();
        appointmentDateField.setColumns(10);

        JLabel monthLabel = new JLabel("Month:");

        String[] months = {
                "January",
                "February",
                "March",
                "April",
                "May",
                "June",
                "July",
                "August",
                "September",
                "October",
                "November",
                "December"
        };

        monthComboBox = new JComboBox<>(months);

        appointmentDetailsArea = new JTextArea();

        doctorAliCheckBox = new JCheckBox("Dr. Ali");
        doctorAhmedCheckBox = new JCheckBox("Dr. Ahmed");

        doctorGroup = new ButtonGroup();
        doctorGroup.add(doctorAliCheckBox);
        doctorGroup.add(doctorAhmedCheckBox);

        JButton bookAppointmentButton = new JButton("Book Appointment");
        bookAppointmentButton.addActionListener(new BookAppointmentListener());

        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(new ClearListener());

        JButton backButton = new JButton("Back");
        backButton.addActionListener(new BackListener());

        JLabel titleLabel = new JLabel("Appointment");

        GroupLayout appointmentLayout = new GroupLayout(appointmentPanel);
        appointmentLayout.setHorizontalGroup(
                appointmentLayout.createParallelGroup(Alignment.LEADING)
                        .addGroup(appointmentLayout.createSequentialGroup()
                                .addGroup(appointmentLayout.createParallelGroup(Alignment.LEADING)
                                        .addGroup(appointmentLayout.createSequentialGroup()
                                                .addGap(80)
                                                .addGroup(appointmentLayout.createParallelGroup(Alignment.LEADING)
                                                        .addComponent(appointmentDetailsArea,
                                                                GroupLayout.PREFERRED_SIZE,
                                                                316,
                                                                GroupLayout.PREFERRED_SIZE)
                                                        .addGroup(appointmentLayout.createSequentialGroup()
                                                                .addGroup(appointmentLayout.createParallelGroup(Alignment.LEADING)
                                                                        .addComponent(appointmentIdLabel)
                                                                        .addComponent(patientIdLabel)
                                                                        .addComponent(doctorSelectionLabel)
                                                                        .addComponent(appointmentDateLabel)
                                                                        .addComponent(monthLabel))
                                                                .addGap(18)
                                                                .addGroup(appointmentLayout.createParallelGroup(Alignment.LEADING)
                                                                        .addComponent(appointmentIdField,
                                                                                GroupLayout.PREFERRED_SIZE,
                                                                                176,
                                                                                GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(patientIdField,
                                                                                GroupLayout.PREFERRED_SIZE,
                                                                                176,
                                                                                GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(appointmentDateField,
                                                                                GroupLayout.PREFERRED_SIZE,
                                                                                176,
                                                                                GroupLayout.PREFERRED_SIZE)
                                                                        .addComponent(monthComboBox,
                                                                                GroupLayout.PREFERRED_SIZE,
                                                                                176,
                                                                                GroupLayout.PREFERRED_SIZE)
                                                                        .addGroup(appointmentLayout.createSequentialGroup()
                                                                                .addComponent(doctorAliCheckBox)
                                                                                .addGap(18)
                                                                                .addComponent(doctorAhmedCheckBox))))
                                                        .addGroup(appointmentLayout.createSequentialGroup()
                                                                .addComponent(bookAppointmentButton)
                                                                .addGap(10)
                                                                .addComponent(clearButton)
                                                                .addGap(10)
                                                                .addComponent(backButton))))
                                        .addGroup(appointmentLayout.createSequentialGroup()
                                                .addGap(246)
                                                .addComponent(titleLabel)))
                                .addContainerGap(170, Short.MAX_VALUE))
        );

        appointmentLayout.setVerticalGroup(
                appointmentLayout.createParallelGroup(Alignment.LEADING)
                        .addGroup(appointmentLayout.createSequentialGroup()
                                .addComponent(titleLabel)
                                .addPreferredGap(ComponentPlacement.RELATED)
                                .addGroup(appointmentLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(appointmentIdLabel)
                                        .addComponent(appointmentIdField,
                                                GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.PREFERRED_SIZE))
                                .addGap(12)
                                .addGroup(appointmentLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(patientIdLabel)
                                        .addComponent(patientIdField,
                                                GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.PREFERRED_SIZE))
                                .addGap(18)
                                .addGroup(appointmentLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(doctorSelectionLabel)
                                        .addComponent(doctorAliCheckBox)
                                        .addComponent(doctorAhmedCheckBox))
                                .addGap(18)
                                .addGroup(appointmentLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(appointmentDateLabel)
                                        .addComponent(appointmentDateField,
                                                GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.PREFERRED_SIZE))
                                .addGap(18)
                                .addGroup(appointmentLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(monthLabel)
                                        .addComponent(monthComboBox,
                                                GroupLayout.PREFERRED_SIZE,
                                                GroupLayout.DEFAULT_SIZE,
                                                GroupLayout.PREFERRED_SIZE))
                                .addGap(18)
                                .addGroup(appointmentLayout.createParallelGroup(Alignment.BASELINE)
                                        .addComponent(bookAppointmentButton)
                                        .addComponent(clearButton)
                                        .addComponent(backButton))
                                .addGap(18)
                                .addComponent(appointmentDetailsArea,
                                        GroupLayout.PREFERRED_SIZE,
                                        120,
                                        GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(50, Short.MAX_VALUE))
        );

        appointmentPanel.setLayout(appointmentLayout);
    }

    public String getSelectedDoctor() throws Exception {

        if (doctorAliCheckBox.isSelected()) {
            return "Dr. Ali";
        }

        if (doctorAhmedCheckBox.isSelected()) {
            return "Dr. Ahmed";
        }

        throw new Exception("Please select a doctor!");
    }

    public void validateAppointment(String appointmentId,
                                    String dateText,
                                    String doctor) throws Exception {

        if (appointmentId.trim().isEmpty() || dateText.trim().isEmpty()) {
            throw new Exception("Please fill all fields!");
        }

        Integer.parseInt(appointmentId);

        int date = Integer.parseInt(dateText);

        if (date < 1 || date > 31) {
            throw new Exception("Date must be between 1 and 31!");
        }

        if (doctor == null || doctor.isEmpty()) {
            throw new Exception("Please select a doctor!");
        }
    }

    public String generateAppointmentDetails(String appointmentId,
                                             String doctor,
                                             String date,
                                             String month) {

        return "Appointment Booked Successfully!\n\n"
                + "Appointment ID: " + appointmentId + "\n"
                + "Patient ID: " + patientIdValue + "\n"
                + "Patient Name: " + patientNameValue + "\n"
                + "Doctor: " + doctor + "\n"
                + "Appointment Date: " + date + " " + month + "\n\n"
                + "You will be contacted on your phone number ("
                + patientPhoneValue + "), "
                + patientNameValue + ".";
    }

    private class BookAppointmentListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            try {

                String doctor = getSelectedDoctor();

                validateAppointment(
                        appointmentIdField.getText(),
                        appointmentDateField.getText(),
                        doctor
                );

                String details = generateAppointmentDetails(
                        appointmentIdField.getText(),
                        doctor,
                        appointmentDateField.getText(),
                        monthComboBox.getSelectedItem().toString()
                );

                appointmentDetailsArea.setText(details);

                JOptionPane.showMessageDialog(
                        null,
                        "Appointment Booked Successfully!"
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Appointment ID and Date must be numeric!"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage()
                );
            }
        }
    }

    private class ClearListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            appointmentIdField.setText("");
            appointmentDateField.setText("");
            monthComboBox.setSelectedIndex(0);
            doctorGroup.clearSelection();
            appointmentDetailsArea.setText("");
        }
    }

    private class BackListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            Patient frame = new Patient();
            frame.setVisible(true);
            dispose();
        }
    }
}