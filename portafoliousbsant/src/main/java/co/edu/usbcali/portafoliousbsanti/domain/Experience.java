package co.edu.usbcali.portafoliousbsek.domain;

import java.util.Date;

public class Experience {

    private Integer experienceId;
    private String position;
    private String company;
    private Date startDate;
    private Date endDate;
    private String description;
    private Boolean currentlyWorking;

    public Experience(Integer experienceId, String position, String company, Date startDate, Date endDate, String description, Boolean currentlyWorking) {
        this.experienceId = experienceId;
        this.position = position;
        this.company = company;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
        this.currentlyWorking = currentlyWorking;
    }

    public Experience() {
    }

    public Integer getExperienceId() {
        return experienceId;
    }

    public void setExperienceId(Integer experienceId) {
        this.experienceId = experienceId;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getCurrentlyWorking() {
        return currentlyWorking;
    }

    public void setCurrentlyWorking(Boolean currentlyWorking) {
        this.currentlyWorking = currentlyWorking;
    }
}
