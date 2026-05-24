package Models;

import java.sql.Date;

public class Family {

    private int familyId;
    private String headFullName;
    private String nationalId;
    private String phone;
    private String location;
    private int familySize;
    private String vulnerabilityLevel;
    private Date registrationDate;

    public Family() {
    }

    public Family(int familyId, String headFullName, String nationalId,
                  String phone, String location, int familySize,
                  String vulnerabilityLevel, Date registrationDate) {
        this.familyId = familyId;
        this.headFullName = headFullName;
        this.nationalId = nationalId;
        this.phone = phone;
        this.location = location;
        this.familySize = familySize;
        this.vulnerabilityLevel = vulnerabilityLevel;
        this.registrationDate = registrationDate;
    }

    public int getFamilyId() {
        return familyId;
    }

    public void setFamilyId(int familyId) {
        this.familyId = familyId;
    }

    public String getHeadFullName() {
        return headFullName;
    }

    public void setHeadFullName(String headFullName) {
        this.headFullName = headFullName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getFamilySize() {
        return familySize;
    }

    public void setFamilySize(int familySize) {
        this.familySize = familySize;
    }

    public String getVulnerabilityLevel() {
        return vulnerabilityLevel;
    }

    public void setVulnerabilityLevel(String vulnerabilityLevel) {
        this.vulnerabilityLevel = vulnerabilityLevel;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Date registrationDate) {
        this.registrationDate = registrationDate;
    }

    @Override
    public String toString() {
        return headFullName;
    }
}