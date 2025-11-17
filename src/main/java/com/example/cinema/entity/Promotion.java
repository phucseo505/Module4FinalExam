package com.example.cinema.entity;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "promotions")
@Data
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tiêu đề là bắt buộc")
    private String title;

    @NotNull(message = "Thời gian bắt đầu là bắt buộc")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "Thời gian kết thúc là bắt buộc")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @NotNull(message = "Mức giảm giá là bắt buộc")
    @Min(value = 10001, message = "Mức giảm giá phải lớn hơn 10.000 VNĐ")
    private Long discountAmount;

    @NotBlank(message = "Chi tiết là bắt buộc")
    @Column(length = 1000)
    private String description;
}
