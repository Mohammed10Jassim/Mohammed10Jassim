package com.rkt.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "appraisalForm")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AppraisalFormEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // Columns for employee marks
    private int qow;
    private int anp;
    private int rnd;
    private int cs;
    private int jndm;
    private int attitude;
    private int cse;
    private int inf;
    private int cnt;
    private int kop;
    private int tnd;
    // Columns for employee review
    private String qowER;
    private String anpER;
    private String rndER;
    private String csER;
    private String jndmER;
    private String attitudeER;
    private String cseER;
    private String infER;
    private String cntER;
    private String kopER;
    private String tndER;
    // Columns for managers marks
    private int m_qow;
    private int m_anp;
    private int m_rnd;
    private int m_cs;
    private int m_jndm;
    private int m_attitude;
    private int m_cse;
    private int m_inf;
    private int m_cnt;
    private int m_kop;
    private int m_tnd;
    //Columns for manager review
    private String m_qowMR;
    private String m_anpMR;
    private String m_rndMR;
    private String m_csMR;
    private String m_jndmMR;
    private String m_attitudeMR;
    private String m_cseMR;
    private String m_infMR;
    private String m_cntMR;
    private String m_kopMR;
    private String m_tndMR;
    private String comment;
    private int isComplete;
    private LocalDate date;
    private int month;
    private int year;

    @ManyToOne
    @JoinColumn
    @JsonIgnore
    private UserEntity userEntity;
}
