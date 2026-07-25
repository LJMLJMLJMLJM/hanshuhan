package org.example.watergatedemo.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class WaterGate {
    private String wagaCode;
    private Double uswl;
    private Double dswl;
    private Double ttfl;
    private String note;
    private LocalDateTime updateDate;
}