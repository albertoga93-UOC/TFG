package com.tfg.reservadeportivas.user.dto;

import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import jakarta.validation.constraints.*;


import java.time.LocalDateTime;

public class AssesmentRequestDto {

    @NotNull(message = "Debe seleccionar la puntuación")
    @Min(0)
    @Max(5)
    private int point;

    @NotBlank(message = "Debe introducir un comentario")
    private String comment;

    public AssesmentRequestDto(int point, String comment) {
        this.point = point;
        this.comment = comment;
    }

    public AssesmentRequestDto() {
    }

    public int getPoint() {
        return point;
    }

    public void setPoint(int point) {
        this.point = point;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

}
