package co.edu.usbcali.portafoliousbsek.domain;

public class socialLinks {

    private Integer linkId;
    private String name;
    private String url;
    private String iconClass;

    public socialLinks(Integer linkId, String name, String url, String iconClass) {
        this.linkId = linkId;
        this.name = name;
        this.url = url;
        this.iconClass = iconClass;
    }

    public socialLinks() {
    }

    public Integer getLinkId() {
        return linkId;
    }

    public void setLinkId(Integer linkId) {
        this.linkId = linkId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getIconClass() {
        return iconClass;
    }

    public void setIconClass(String iconClass) {
        this.iconClass = iconClass;
    }
}
