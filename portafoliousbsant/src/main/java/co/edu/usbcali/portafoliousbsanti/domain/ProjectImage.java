package co.edu.usbcali.portafoliousbsek.domain;

public class ProjectImage {

    private Integer imageId;
    private String imageUrl;
    private String caption;

    public ProjectImage(Integer imageId, String imageUrl, String caption) {
        this.imageId = imageId;
        this.imageUrl = imageUrl;
        this.caption = caption;
    }

    public ProjectImage() {
    }

    public Integer getImageId() {
        return imageId;
    }

    public void setImageId(Integer imageId) {
        this.imageId = imageId;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }
}
