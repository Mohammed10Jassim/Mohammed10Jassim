package com.rkt.app.dto.requestDto.appraisalForm;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppraisalFormManagerDto {
    private long id;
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
    private long user_id;
}
