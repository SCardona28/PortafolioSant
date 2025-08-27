package co.edu.usbcali.portafoliousbsek.domain;

import org.hibernate.type.descriptor.jdbc.TimestampWithTimeZoneJdbcType;

import java.util.Date;

public class Messages {

    private Integer messageId;
    private String senderName;
    private String senderEmail;
    private String content;
    private Boolean isRead;
    private TimestampWithTimeZoneJdbcType receivedAt;

    public Messages(Integer messageId, String senderName, String senderEmail, String content, Boolean isRead, TimestampWithTimeZoneJdbcType receivedAt) {
        this.messageId = messageId;
        this.senderName = senderName;
        this.senderEmail = senderEmail;
        this.content = content;
        this.isRead = isRead;
        this.receivedAt = receivedAt;
    }

    public Messages() {
    }

    public Integer getMessageId() {
        return messageId;
    }

    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public void setSenderEmail(String senderEmail) {
        this.senderEmail = senderEmail;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Boolean getRead() {
        return isRead;
    }

    public void setRead(Boolean read) {
        isRead = read;
    }

    public TimestampWithTimeZoneJdbcType getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(TimestampWithTimeZoneJdbcType receivedAt) {
        this.receivedAt = receivedAt;
    }
}
