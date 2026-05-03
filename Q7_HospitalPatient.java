import java.util.Scanner;
class Patient {
    protected int patientID;
    protected String name;
    protected String disease;
    private String medicalReport;
    public Patient(int patientID, String name, String disease) {
        this.patientID = patientID;
        this.name = name;
        this.disease = disease;
        this.medicalReport = "Report pending";
    }
    public void updateMedicalReport(String report) {
        this.medicalReport = report;
    }
    private String getMedicalReport() {
        return medicalReport;
    }
    public void display() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Name: " + name);
        System.out.println("Disease: " + disease);
        System.out.println("Medical Report: " + getMedicalReport());
    }
    public String treatmentPriority() {
        return "Normal";
    }
}
class EmergencyPatient extends Patient {
    public EmergencyPatient(int patientID, String name, String disease) {
        super(patientID, name, disease);
    }
    @Override
    public String treatmentPriority() {
        return "EMERGENCY - Immediate Attention Required!";
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Priority: " + treatmentPriority());
    }
}
public class Q7_HospitalPatient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter patient ID: ");
        int pid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter patient name: ");
        String pname = sc.nextLine();
        System.out.print("Enter disease: ");
        String disease = sc.nextLine();
        System.out.print("Enter medical report: ");
        String report = sc.nextLine();
        System.out.print("Enter emergency patient ID: ");
        int eid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter emergency patient name: ");
        String ename = sc.nextLine();
        System.out.print("Enter emergency disease: ");
        String edisease = sc.nextLine();
        Patient p = new Patient(pid, pname, disease);
        p.updateMedicalReport(report);
        System.out.println("\n--- Patient Details ---");
        p.display();
        System.out.println("Priority: " + p.treatmentPriority());
        EmergencyPatient ep = new EmergencyPatient(eid, ename, edisease);
        ep.updateMedicalReport("Critical condition");
        System.out.println("\n--- Emergency Patient Details ---");
        ep.display();
        sc.close();
    }
}
