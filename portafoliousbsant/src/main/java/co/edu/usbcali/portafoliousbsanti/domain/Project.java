package co.edu.usbcali.portafoliousbsek.domain;

import java.util.Date;

public class Project {

    private Integer projectId;
    private String title;
    private String description;
    private String primaryImage;
    private String demoUrl;
    private String repoUrl;
    private Date dateCompleted;
    private String category;
    private Boolean visible;

    public Project(Integer projectId, String title, String description, String primaryImage, String demoUrl, String repoUrl, Date dateCompleted, String category, Boolean visible) {
        this.projectId = projectId;
        this.title = title;
        this.description = description;
        this.primaryImage = primaryImage;
        this.demoUrl = demoUrl;
        this.repoUrl = repoUrl;
        this.dateCompleted = dateCompleted;
        this.category = category;
        this.visible = visible;
    }

    public Project() {
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPrimaryImage() {
        return primaryImage;
    }

    public void setPrimaryImage(String primaryImage) {
        this.primaryImage = primaryImage;
    }

    public String getDemoUrl() {
        return demoUrl;
    }

    public void setDemoUrl(String demoUrl) {
        this.demoUrl = demoUrl;
    }

    public String getRepoUrl() {
        return repoUrl;
    }

    public void setRepoUrl(String repoUrl) {
        this.repoUrl = repoUrl;
    }

    public Date getDateCompleted() {
        return dateCompleted;
    }

    public void setDateCompleted(Date dateCompleted) {
        this.dateCompleted = dateCompleted;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getVisible() {
        return visible;
    }

    public void setVisible(Boolean visible) {
        this.visible = visible;
    }
}
