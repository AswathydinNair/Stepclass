import java.time.LocalDate; 
import java.util.*; 
final class MedicalRecord { 
private final String recordId; 
private final String patientDNA; 
private final String[] allergies; 
private final String[] medicalHistory; 
private final LocalDate birthDate; 
    private final String bloodType; 
 
    public MedicalRecord(String recordId, String patientDNA, String[] allergies, 
String[] medicalHistory, LocalDate birthDate, String bloodType) { 
        if (recordId == null || patientDNA == null || bloodType == null) throw new 
IllegalArgumentException("Invalid data"); 
        this.recordId = recordId; 
        this.patientDNA = patientDNA; 
        this.allergies = Arrays.copyOf(allergies, allergies.length); 
        this.medicalHistory = Arrays.copyOf(medicalHistory, medicalHistory.length); 
        this.birthDate = birthDate; 
        this.bloodType = bloodType; 
    } 
 
    public String getRecordId() { return recordId; } 
    public String getPatientDNA() { return patientDNA; } 
    public String[] getAllergies() { return Arrays.copyOf(allergies, 
allergies.length); } 
    public String[] getMedicalHistory() { return Arrays.copyOf(medicalHistory, 
medicalHistory.length); } 
    public LocalDate getBirthDate() { return birthDate; } 
    public String getBloodType() { return bloodType; } 
 
    public final boolean isAllergicTo(String substance) { 
        for (String allergy : allergies) if (allergy.equalsIgnoreCase(substance)) 
return true; 
        return false; 
    } 
 
    public String toString() { 
        return "RecordID=" + recordId + ", BloodType=" + bloodType + ", BirthDate=" 
+ birthDate; 
    } 
} 
 
class Patient { 
    private final String patientId; 
    private final MedicalRecord medicalRecord; 
    private String currentName; 
    private String emergencyContact; 
    private String insuranceInfo; 
    private int roomNumber; 
    private String attendingPhysician; 
 
    Patient(String patientId, String name) { 
        this.patientId = patientId; 
        this.currentName = name; 
        this.medicalRecord = null; 
    } 
 
    Patient(String patientId, String name, String emergencyContact, String 
insuranceInfo, MedicalRecord record) { 
        this.patientId = patientId; 
        this.currentName = name; 
        this.emergencyContact = emergencyContact; 
        this.insuranceInfo = insuranceInfo; 
        this.medicalRecord = record; 
    } 
 
    Patient(String patientId, MedicalRecord record) { 
        this.patientId = patientId; 
        this.medicalRecord = record; 
    } 
 
    String getBasicInfo() { 
        return "PatientID=" + patientId + ", Name=" + currentName + ", Physician=" 
+ attendingPhysician; 
    } 
 
    public String getPublicInfo() { 
        return "Name=" + currentName + ", Room=" + roomNumber; 
    } 
 
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; } 
    public void setAttendingPhysician(String attendingPhysician) { 
this.attendingPhysician = attendingPhysician; } 
 
    public String toString() { 
        return "PatientID=" + patientId + ", Name=" + currentName + ", Emergency=" 
+ emergencyContact; 
    } 
} 
 
class Doctor { 
    private final String licenseNumber; 
    private final String specialty; 
    private final Set<String> certifications; 
    public Doctor(String licenseNumber, String specialty, Set<String> 
certifications) { 
        this.licenseNumber = licenseNumber; 
        this.specialty = specialty; 
        this.certifications = new HashSet<>(certifications); 
    } 
    public String toString() { return "Doctor " + specialty + " License=" + 
licenseNumber; } 
} 
 
class Nurse { 
    private final String nurseId; 
    private final String shift; 
    private final List<String> qualifications; 
    public Nurse(String nurseId, String shift, List<String> qualifications) { 
        this.nurseId = nurseId; 
        this.shift = shift; 
        this.qualifications = new ArrayList<>(qualifications); 
    } 
    public String toString() { return "Nurse " + nurseId + " Shift=" + shift; } 
} 
 
class Administrator { 
    private final String adminId; 
    private final List<String> accessPermissions; 
    public Administrator(String adminId, List<String> accessPermissions) { 
        this.adminId = adminId; 
        this.accessPermissions = new ArrayList<>(accessPermissions); 
    } 
    public String toString() { return "Admin " + adminId; } 
} 
 
public class HospitalSystem { 
    private final Map<String, Object> patientRegistry = new HashMap<>(); 
    public static final String POLICY_PRIVACY = "Strict Patient Privacy"; 
    public static final String POLICY_ACCESS = "Role Based Access"; 
 
    public boolean admitPatient(Object patient, Object staff) { 
        if (validateStaffAccess(staff, patient)) { 
            patientRegistry.put(patient.toString(), patient); 
            return true; 
        } 
        return false; 
    } 
 
    private boolean validateStaffAccess(Object staff, Object patient) { 
        if (staff instanceof Doctor || staff instanceof Administrator) return true; 
        return false; 
    } 
 
    String getRegistrySummary() { 
        return patientRegistry.keySet().toString(); 
    } 
 
public static void main(String[] args) { 
MedicalRecord record = new MedicalRecord("R001", "DNA123", new 
String[]{"Peanuts"}, new String[]{"Asthma"}, LocalDate.of(1990, 5, 15), "O+"); 
Patient p1 = new Patient("P001", "Alice", "1234567890", "InsuranceA", 
record); 
Doctor d1 = new Doctor("D001", "Cardiology", Set.of("MD", "PhD")); 
HospitalSystem hs = new HospitalSystem(); 
System.out.println(hs.admitPatient(p1, d1)); 
System.out.println(hs.getRegistrySummary()); 
} 
} 
