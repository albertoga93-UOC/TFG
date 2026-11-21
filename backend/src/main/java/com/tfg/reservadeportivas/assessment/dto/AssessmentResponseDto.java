package com.tfg.reservadeportivas.assessment.dto;

import java.time.LocalDateTime;

public class AssessmentResponseDto {

    private int point;
    private String comment;
    private LocalDateTime date;
    private String userName;

    public AssessmentResponseDto(
            int point,
            String comment,
            LocalDateTime date,
            String userName) {

        this.point = point;
        this.comment = comment;
        this.date = date;
        this.userName = userName;
    }

    public AssessmentResponseDto() {
    }

    public void setPoint(int point) {
        this.point = point;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public int getPoint() {
        return point;
    }

    public String getComment() {
        return comment;
    }

    public LocalDateTime getdate() {
        return date;
    }

    public String getUserName() {
        return userName;
    }
}