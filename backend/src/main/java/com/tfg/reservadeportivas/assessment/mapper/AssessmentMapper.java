package com.tfg.reservadeportivas.assessment.mapper;

import com.tfg.reservadeportivas.assessment.dto.AssessmentResponseDto;
import com.tfg.reservadeportivas.assessment.entity.Assessment;
import org.springframework.stereotype.Component;


@Component
public class AssessmentMapper {

    public AssessmentResponseDto assessmentToDto(Assessment assessment){
        return new AssessmentResponseDto(
                assessment.getPoint(),
                assessment.getComment(),
                assessment.getDate(),
                assessment.getBooking().getUser().getName()
        );
    }
}
