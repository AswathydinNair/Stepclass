import java.io.Serializable; 
import java.util.Date; 
import java.util.Objects; 
 
public class EmployeeBean implements Serializable { 
    private String employeeId; 
    private String firstName; 
    private String lastName; 
    private double salary; 
    private String department; 
    private Date hireDate; 
    private boolean isActive; 
 
    public EmployeeBean() {} 
    public EmployeeBean(String employeeId, String firstName, String lastName, 
                        double salary, String department, Date hireDate, boolean 
isActive) { 
        this.employeeId = employeeId; 
        this.firstName = firstName; 
        this.lastName = lastName; 
        this.salary = salary; 
        this.department = department; 
        this.hireDate = hireDate; 
        this.isActive = isActive; 
    } 
 
    public String getEmployeeId() { return employeeId; } 
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; } 
 
    public String getFirstName() { return firstName; } 
    public void setFirstName(String firstName) { this.firstName = firstName; } 
 
    public String getLastName() { return lastName; } 
    public void setLastName(String lastName) { this.lastName = lastName; } 
 
    public double getSalary() { return salary; } 
    public void setSalary(double salary) { if (salary >= 0) this.salary = salary; } 
 
    public String getDepartment() { return department; } 
    public void setDepartment(String department) { this.department = department; } 
 
    public Date getHireDate() { return hireDate; } 
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; } 
 
    public boolean isActive() { return isActive; } 
    public void setActive(boolean active) { isActive = active; } 
 
    public String getFullName() { return firstName + " " + lastName; } 
    public int getYearsOfService() { 
        long diff = new Date().getTime() - hireDate.getTime(); 
        return (int)(diff / (1000L * 60 * 60 * 24 * 365)); 
    } 
    public String getFormattedSalary() { 
        return String.format("$%.2f", salary); 
    } 
 
    public void setFullName(String fullName) { 
        String[] parts = fullName.split(" "); 
        if (parts.length >= 2) { 
            this.firstName = parts[0]; 
            this.lastName = parts[1]; 
        } 
    } 
 
    @Override 
    public String toString() { 
        return "EmployeeBean{" + 
                "employeeId='" + employeeId + '\'' + 
                ", fullName='" + getFullName() + '\'' + 
                ", salary=" + getFormattedSalary() + 
                ", department='" + department + '\'' + 
                ", yearsOfService=" + getYearsOfService() + 
                ", isActive=" + isActive + 
                '}'; 
    } 
 
    @Override 
    public boolean equals(Object o) { 
        if (this == o) return true; 
        if (!(o instanceof EmployeeBean)) return false; 
        EmployeeBean that = (EmployeeBean) o; 
        return Objects.equals(employeeId, that.employeeId); 
    } 
 
    @Override 
    public int hashCode() { 
        return Objects.hash(employeeId); 
    } 
 
    public static void main(String[] args) { 
        EmployeeBean emp1 = new EmployeeBean("E001", "Aditi", "Smith", 
                50000, "HR", new Date(120, 0, 1), true); 
        System.out.println(emp1); 
 
        EmployeeBean emp2 = new EmployeeBean(); 
        emp2.setEmployeeId("E002"); 
        emp2.setFullName("Manya"); 
        emp2.setSalary(60000); 
        emp2.setDepartment("IT"); 
        emp2.setHireDate(new Date(118, 5, 10)); 
        emp2.setActive(true); 
        System.out.println(emp2); 
    } 
} 
