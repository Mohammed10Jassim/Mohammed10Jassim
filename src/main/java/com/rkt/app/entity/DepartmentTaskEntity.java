package com.rkt.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "department_tasks")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
//@EntityListeners(AuditingEntityListener.class)
public class DepartmentTaskEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,name = "task_name",nullable = false)
    private String taskName;

    @Column(name = "task_description",nullable = false)
    private String taskDescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_code",nullable = false)
    private DepartmentEntity departmentEntity;

    private boolean status;

}
