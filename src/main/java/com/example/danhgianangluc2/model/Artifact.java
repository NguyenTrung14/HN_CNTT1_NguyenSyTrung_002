package com.example.danhgianangluc2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Artifact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ten khong duoc de trong")
    @Size(min = 5, max = 150, message = "Ten hien vat phai tu 5 den 150 ky tu")
    private String name;

    @NotBlank(message = "Nguon goc khong duoc de trong")
    private String origin;

    @PastOrPresent(message = "Ngay tiep nhan khong duoc o tuong lai")
    private LocalDate date;
}