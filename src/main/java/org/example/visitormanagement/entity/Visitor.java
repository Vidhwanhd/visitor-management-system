package org.example.visitormanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "visitor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "first_name", nullable = false, length = 60)
    private String firstName;

    @NotBlank
    @Column(name = "last_name", nullable = false, length = 60)
    private String lastName;

    @Email
    @Column(length = 100)
    private String email;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String phone;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String company;

    @Column(name = "id_card_number", unique = true, length = 50)
    private String idCardNumber;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String vehicleNumber;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}