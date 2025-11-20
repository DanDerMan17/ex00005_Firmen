package at.kaindor.htl.ex0005_firmen;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "Company")
@Data
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;
    private String email;

    @JsonFormat(pattern = "M/d/yyyy")
    private LocalDate companyFoundation;
    private int salesVolume;
    private String country;

    @JsonProperty("companyBoss")
    private String boss;
}
