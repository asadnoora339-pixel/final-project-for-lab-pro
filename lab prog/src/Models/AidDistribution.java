package Models;

import java.sql.Date;

public class AidDistribution {

    private int distributionId;

    private Family family;
    private User user;
    private Organization organization;

    private String aidType;

    private Date distributionDate;

    public AidDistribution() {
    }

    public AidDistribution(int distributionId,
                           Family family,
                           User user,
                           Organization organization,
                           String aidType,
                           Date distributionDate) {

        this.distributionId = distributionId;
        this.family = family;
        this.user = user;
        this.organization = organization;
        this.aidType = aidType;
        this.distributionDate = distributionDate;
    }

    public int getDistributionId() {
        return distributionId;
    }

    public void setDistributionId(int distributionId) {
        this.distributionId = distributionId;
    }

    public Family getFamily() {
        return family;
    }

    public void setFamily(Family family) {
        this.family = family;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public String getAidType() {
        return aidType;
    }

    public void setAidType(String aidType) {
        this.aidType = aidType;
    }

    public Date getDistributionDate() {
        return distributionDate;
    }

    public void setDistributionDate(Date distributionDate) {
        this.distributionDate = distributionDate;
    }
}