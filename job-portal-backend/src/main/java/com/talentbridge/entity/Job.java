package com.talentbridge.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 2000)
    private String description;
    private String skills;
    private String salary;
    private String location;
    private String jobType;
    private String experience;
    private Long companyId;
    private Long postedBy;
    private Instant createdAt = Instant.now();
}
