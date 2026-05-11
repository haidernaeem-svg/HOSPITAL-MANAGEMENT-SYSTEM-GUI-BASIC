import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

// ========== Classes ==========

class Person {
    protected String name;
    protected int age;
    protected String gender;

    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
}

class Doctor extends Person {
    private String specialization;
    private int doctorId;

    public Doctor(String name, int age, String gender, int doctorId, String specialization) {
        super(name, age, gender);
        this.doctorId = doctorId;
        this.specialization = specialization;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String toString() {
        return "Dr. " + name + " (ID: " + doctorId + ", " + specialization + ")";
    }
}

class Patient extends Person {
    private int patientId;

    public Patient(String name, int age, String gender, int patientId) {
        super(name, age, gender);
        this.patientId = patientId;
    }

    public int getPatientId() {
        return patientId;
    }

    public String toString() {
        return "Patient: " + name + " (ID: " + patientId + ")";
    }
}

class Appointment {
    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String date;

    public Appointment(int appointmentId, Doctor doctor, Patient patient, String date) {
        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }

    public String toString() {
        return "Appointment ID: " + appointmentId +
                "\nDate: " + date +
                "\nDoctor: " + doctor +
                "\nPatient: " + patient;
    }
}

class HospitalManagementSystem {
    private List<Doctor> doctors = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();
    private int doctorIdCounter = 1;
    private int patientIdCounter = 1;
    private int appointmentIdCounter = 1;

    public void addDoctor(String name, int age, String gender, String specialization) {
        Doctor doctor = new Doctor(name, age, gender, doctorIdCounter++, specialization);
        doctors.add(doctor);
    }

    public void addPatient(String name, int age, String gender) {
        Patient patient = new Patient(name, age, gender, patientIdCounter++);
        patients.add(patient);
    }

    public void scheduleAppointment(int doctorId, int patientId, String date) {
        Doctor doctor = findDoctorById(doctorId);
        Patient patient = findPatientById(patientId);
        if (doctor != null && patient != null) {
            Appointment appointment = new Appointment(appointmentIdCounter++, doctor, patient, date);
            appointments.add(appointment);
        } else {
            JOptionPane.showMessageDialog(null, "Doctor or Patient not found.");
        }
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    private Doctor findDoctorById(int id) {
        for (Doctor d : doctors) {
            if (d.getDoctorId() == id) return d;
        }
        return null;
    }

    private Patient findPatientById(int id) {
        for (Patient p : patients) {
            if (p.getPatientId() == id) return p;
        }
        return null;
    }
}

// ========== GUI ==========

public class HospitalGUI {
    private static HospitalManagementSystem hms = new HospitalManagementSystem();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HospitalGUI::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("🏥 Hospital Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLocationRelativeTo(null);

        JLabel header = new JLabel("Hospital Management System", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 22));
        header.setForeground(new Color(0, 102, 204));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Buttons
        JButton addDoctorBtn = new JButton("➕ Add Doctor");
        JButton addPatientBtn = new JButton("➕ Add Patient");
        JButton scheduleAppointmentBtn = new JButton("📅 Schedule Appointment");
        JButton viewDoctorsBtn = new JButton("👨‍⚕️ View Doctors");
        JButton viewPatientsBtn = new JButton("🧑‍🤝‍🧑 View Patients");
        JButton viewAppointmentsBtn = new JButton("📋 View Appointments");

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        for (JButton btn : new JButton[]{addDoctorBtn, addPatientBtn, scheduleAppointmentBtn,
                viewDoctorsBtn, viewPatientsBtn, viewAppointmentsBtn}) {
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setFont(new Font("SansSerif", Font.PLAIN, 16));
            btn.setBackground(new Color(240, 248, 255));
            btn.setFocusPainted(false);
            btn.setMaximumSize(new Dimension(300, 40));
            buttonPanel.add(btn);
            buttonPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        // Actions
        addDoctorBtn.addActionListener(HospitalGUI::addDoctorDialog);
        addPatientBtn.addActionListener(HospitalGUI::addPatientDialog);
        scheduleAppointmentBtn.addActionListener(HospitalGUI::scheduleAppointmentDialog);
        viewDoctorsBtn.addActionListener(e -> showListDialog("Doctors List", hms.getDoctors()));
        viewPatientsBtn.addActionListener(e -> showListDialog("Patients List", hms.getPatients()));
        viewAppointmentsBtn.addActionListener(e -> showListDialog("Appointments", hms.getAppointments()));

        frame.setLayout(new BorderLayout());
        frame.add(header, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private static void addDoctorDialog(ActionEvent e) {
        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField gender = new JTextField();
        JTextField specialization = new JTextField();

        Object[] message = {
                "Name:", name,
                "Age:", age,
                "Gender:", gender,
                "Specialization:", specialization
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add Doctor", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                hms.addDoctor(name.getText(), Integer.parseInt(age.getText()), gender.getText(), specialization.getText());
                JOptionPane.showMessageDialog(null, "Doctor added successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid input.");
            }
        }
    }

    private static void addPatientDialog(ActionEvent e) {
        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField gender = new JTextField();

        Object[] message = {
                "Name:", name,
                "Age:", age,
                "Gender:", gender
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add Patient", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                hms.addPatient(name.getText(), Integer.parseInt(age.getText()), gender.getText());
                JOptionPane.showMessageDialog(null, "Patient added successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid input.");
            }
        }
    }

    private static void scheduleAppointmentDialog(ActionEvent e) {
        JTextField doctorId = new JTextField();
        JTextField patientId = new JTextField();
        JTextField date = new JTextField();

        Object[] message = {
                "Doctor ID:", doctorId,
                "Patient ID:", patientId,
                "Date (YYYY-MM-DD):", date
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Schedule Appointment", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                hms.scheduleAppointment(Integer.parseInt(doctorId.getText()), Integer.parseInt(patientId.getText()), date.getText());
                JOptionPane.showMessageDialog(null, "Appointment scheduled.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid input.");
            }
        }
    }

    private static void showListDialog(String title, List<?> list) {
        StringBuilder sb = new StringBuilder();
        for (Object item : list) {
            sb.append(item.toString()).append("\n---------------------------\n");
        }
        if (sb.length() == 0) {
            sb.append("No data available.");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));

        JOptionPane.showMessageDialog(null, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }
}
