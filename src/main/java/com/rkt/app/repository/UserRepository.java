package com.rkt.app.repository;

import com.rkt.app.entity.UserEntity;
import com.rkt.app.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
//    List<UserEntity> findByRole(Role role);
    boolean existsByEmail(String email);


    UserEntity findByEmail(String username);

    @Query("select u.name from UserEntity u where u.id = ?1")
    String getNameOfUser(long id);


    Page<UserEntity> findByName(String name, Pageable pageable);

    @Query(value =
            """
                select * from users
                where id not in (select user_id FROM user_assigned_project
                where project_id=?1)
            """,nativeQuery = true)
    List<UserEntity> getAllUsersNotAssignedToProject(long projectId);

    @Override
    Optional<UserEntity> findById(Long aLong);

    Page<UserEntity> findByNameContainsIgnoreCase(String name, Pageable pageable);

    boolean existsByIdAndSetOfTicket_CategoryAndSetOfTicket_State(Long id, String category, long state);

    @Query(value = """
            SELECT e.emp_id ,e.name ,u.email, e.phone,d.department_name, DATE_FORMAT(e.dob, '%d-%m-%Y') AS DOB, e.address, e.state, e.country, e.zip_code ,u.manager_name
            FROM employee e
            join (
            	SELECT u2.*, coalesce( u1.name, "NO MANAGER") as manager_name
            	FROM users u2
            	left join users u1
            	on u2.manager= u1.id
            ) as u
            on e.user_id = u.id
            join department d on e.department_entity_code = d.code
            order by e.emp_id
            """, nativeQuery = true)
    List<Object[]> getAllUserInfo();

    @Query(value = """
            SELECT u.email
            FROM user_role ur
            join users u on ur.user_id = u.id
            join roles r on ur.role_id = r.role_id
            where r.role like "Asset-Manager"
            """ , nativeQuery = true)
    String[] findAssetManagerMailList();

    @Query(value = """
            SELECT u.email
            FROM user_role ur
            join users u on ur.user_id = u.id
            join roles r on ur.role_id = r.role_id
            where r.role like "Administrator"
            """ , nativeQuery = true)
    String[] findAdministratorMailList();


    @Query(value = "SELECT u.email FROM Users u WHERE u.id IN (:userIds)", nativeQuery = true)
    List<String> findEmailsByUserIds(@Param("userIds") List<Long> userIds);

    @Modifying
    @Query(value = "UPDATE users SET last_asset_ack_sent = CURRENT_DATE WHERE id IN (:userIds)", nativeQuery = true)
    void updateLastAssetAckSent(@Param("userIds") List<Long> userIds);

    @Query(value = """
            SELECT u.id,
                   e.code,
                   u.name,
                   u.email,
                   mgr.name,
                   u.status
            FROM users u
            JOIN employee e ON e.user_id = u.id
            LEFT JOIN users mgr ON mgr.id = u.manager
            WHERE :formFilled = false
                OR (
                       EXISTS(SELECT 1 FROM pf_form pf WHERE pf.user_id = u.id)
                    OR EXISTS(SELECT 1 FROM esic_form ef WHERE ef.user_id = u.id)
                    OR EXISTS(SELECT 1 FROM payment_gratuity_form_entity pgf WHERE pgf.user_id = u.id)
                    OR EXISTS(SELECt 1 FROM joining_form jf WHERE jf.user_id = u.id)
                    OR EXISTS(SELECT 1 FROM nomination_declaration_form_entity ndf WHERE ndf.user_id = u.id)
                    OR EXISTS(SELECT 1 FROM non_disclosure_agreement_form ndaf WHERE  ndaf.user_id = u.id)
                    OR EXISTS(SELECt 1 FROM  revised_form rf WHERE rf.user_id = u.id)
                )
               """,nativeQuery = true)
    List<Object[]> findUsersWithFormFilled(@Param("formFilled") boolean formFilled);


}
