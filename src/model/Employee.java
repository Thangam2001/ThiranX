package model;

public class Employee {
    private int  employeeID;
    private String name;
    private String email;
    private String password;
    private String dob;
    private String mobileNo;
    private Role role;
    private int reportingTo;

    public int getEmployeeID () {
        return employeeID;
    }

    public void setEmployeeID (int employeeID) {
        this.employeeID = employeeID;
    }

    public String getName () {
        return name;
    }

    public void setName (String name) {
        this.name = name;
    }

    public String getEmail () {
        return email;
    }

    public void setEmail (String email) {
        this.email = email;
    }

    public String getPassword () {
        return password;
    }

    public void setPassword (String password) {
        this.password = password;
    }

    public String getDob () {
        return dob;
    }

    public void setDob (String dob) {
        this.dob = dob;
    }

    public String getMobileNo () {
        return mobileNo;
    }

    public void setMobileNo (String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public Role getRole () {
        return role;
    }

    public void setRole (Role role) {
        this.role = role;
    }

    public int getReportingTo () {
        return reportingTo;
    }

    public void setReportingTo (int reportingTo) {
        this.reportingTo = reportingTo;
    }
}
