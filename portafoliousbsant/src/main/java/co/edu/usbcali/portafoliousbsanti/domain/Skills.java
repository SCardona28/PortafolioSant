package co.edu.usbcali.portafoliousbsek.domain;

public class Skills {

    private Integer skillId;
    private String name;
    private Integer level;
    private Boolean IsTechnical;

    public Skills(Integer skillId, String name, Integer level, Boolean isTechnical) {
        this.skillId = skillId;
        this.name = name;
        this.level = level;
        IsTechnical = isTechnical;
    }

    public Skills() {
    }

    public Integer getSkillId() {
        return skillId;
    }

    public void setSkillId(Integer skillId) {
        this.skillId = skillId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Boolean getTechnical() {
        return IsTechnical;
    }

    public void setTechnical(Boolean technical) {
        IsTechnical = technical;
    }
}
