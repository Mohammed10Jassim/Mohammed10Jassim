package com.rkt.app.repository;

import com.rkt.app.entity.AppraisalFormEntity;
import com.rkt.app.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public interface AppraisalFormRepository extends JpaRepository <AppraisalFormEntity , Long> {
    @Override
    Optional<AppraisalFormEntity> findById(Long aLong);

    Optional<AppraisalFormEntity> findByUserEntity(UserEntity userEntity);

    List<AppraisalFormEntity> findAppraisalFormEntityByUserEntity(UserEntity userEntity);

    @Query(value = """
            SELECT * FROM appraisal_form a
            WHERE a.user_entity_id = ?
            and a.month= ? 
            and a.year = ?
            """ , nativeQuery = true)
    List<AppraisalFormEntity> findByUserIdAndRecordDateBetween(long id, int month, int year);

    @Query(value = """
            SELECT * FROM appraisal_form a
            where user_entity_id = ?
            and a.year= ? 
            and a.month = ?
            """ , nativeQuery = true)
    List<AppraisalFormEntity> findAppraisalFormEntityByUserYearMonth(long userId ,int year, int month);

    @Query(
            value = """
                     select email from users
                    where id not in
                    (SELECT user_entity_id
                    FROM appraisal_form a
                    where a.month = month(curdate())
                    )
                    and users.status = 1
                    """, nativeQuery = true
    )
    String[] getUserNotInFeedbackForm();

    @Query(value = """
            select u.name , e.emp_id from users u
            join employee e
            on e.user_id = u.id
            where id not in
            (SELECT user_entity_id
            FROM appraisal_form a
            where a.month = ?
            and
            a.year = ?
            )
            and u.status = 1
            order by u.name
            """, nativeQuery = true)
    List<Map<?,?>> getNotSubmittedEmployee(int month, int year);

    @Query(value = """
            select emp.emp_id, u.name, case  when ap.is_complete is null then 0 else ap.is_complete end as is_complete
            from users u
            inner join employee emp
            on u.id = emp.user_id
            left join (
                select *
                from appraisal_form a
                where a.month = ?
                and a.year = ?
            ) as ap
            on u.id = ap.user_entity_id
            order by u.name;
            """, nativeQuery = true)
    List<Map<?,?>> getSubmittedEmployee(int month, int year);

    @Query(value = """
            SELECT month,is_complete FROM appraisal_form
            where year=?
            and
            user_entity_id=?;
            """, nativeQuery = true)
    List<Map<?,?>> getUserFeedbackYearlyStats(int year, long userId);

    @Query(value = """
            select emp.emp_id, u.name,u.id, case  when ap.is_complete is null then 0 else ap.is_complete end as is_complete
            from users u
            inner join employee emp
            on u.id = emp.user_id
            left join (
                select *
                from appraisal_form a
                where a.month = ?1
                and a.year = ?2
            ) as ap
            on u.id = ap.user_entity_id
            where u.manager=?3
            order by u.name;
            """, nativeQuery = true)
    List<Map<?,?>> getSubmittedEmployeeForManager(int month, int year, long managerId);

    @Query(value = """
            SELECT
            ?2,
            AVG(qow) AS qow, AVG(anp) AS anp, AVG(rnd) AS rnd, AVG(cs) AS cs, AVG(jndm) AS jndm, AVG(attitude) AS attitude, AVG(cse) AS cse, AVG(inf) AS inf, AVG(cnt) AS cnt, AVG(kop) AS kop, AVG(tnd) AS tnd,\s
            AVG(m_qow) AS m_qow, AVG(m_anp) AS m_anp, AVG(m_rnd) AS m_rnd, AVG(m_cs) AS m_cs, AVG(m_jndm) AS m_jndm, AVG(m_attitude) AS m_attitude, AVG(m_cse) AS m_cse, AVG(m_inf) AS m_inf, AVG(m_cnt) AS m_cnt, AVG(m_kop) AS m_kop, AVG(m_tnd) AS m_tnd
            FROM appraisal_form
            WHERE user_entity_id = ?2
            AND (
                (month >= 4 AND year = ?1)  -- April to December of given year
                OR
                (month <= 3 AND year = ?1 + 1)  -- January to March of next year
            )
            GROUP BY user_entity_id;
            """, nativeQuery = true)
    Map<String, Object> getAnnualAppraisalFormData(int year, long userId);

//    boolean existsByUserEntityAndYearAndQuarter(UserEntity userEntity, int year, int quarter);
}
