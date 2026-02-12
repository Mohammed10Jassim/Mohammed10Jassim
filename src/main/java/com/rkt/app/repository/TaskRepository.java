package com.rkt.app.repository;

import com.rkt.app.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {
    List<TaskEntity> findByAssignedUser_IdAndTaskDate(Long id, LocalDate taskDate);

    @Query("select t from TaskEntity t where t.projectEntity.id = ?1")
    List<TaskEntity> findByProjectEntity_Id(Long id);

    @Query(value = """
                SELECT  t.id as task_id, u.name as username, t.task_date, t.billable, t.minutes, t.task_title, t.task_description
                FROM tasks t
                inner join users u
                on t.assigned_user_id = u.id
                where t.project_entity_id = ?1
            """, nativeQuery = true)
    List<Object[]> getAllTasksOfProject(long projectId);

    @Query(value = """
              SELECT u.name, e.emp_id, SUM(t.minutes) AS total_time, t.billable,
              DAY(t.task_date) AS date, d.department_name,coalesce( u2.name,"no manager") as manager
              FROM users u
              INNER JOIN tasks t ON u.id = t.assigned_user_id
              INNER JOIN employee e ON u.id = e.user_id
              join department d on e.department_entity_code = d.code
              LEFT JOIN users u2 ON u.manager = u2.id
              WHERE
              MONTH(t.task_date) = ?1 AND YEAR(t.task_date) = ?2
              GROUP BY
              t.task_date, u.name, e.emp_id, t.billable
              """, nativeQuery = true)
    List<Object[]> getAllTaskOfMonth(int month, int year);

    @Query(value = """
            select t.id,t.billable,t.minutes,t.task_date,t.task_description,t.task_title
            from tasks t
            where assigned_user_id = (select user_id from employee e where e.code = ?3)
            and month(t.task_date) = ?1
            and year(t.task_date) = ?2""", nativeQuery = true)
    List<Object[]> getAllTaskOfMonthOfUser(int month, int year, long code);

    @Query(value = """
            select t.id,t.billable,t.minutes,t.task_date,t.task_description,t.task_title
            from tasks t
            where assigned_user_id = (select user_id from employee e where e.code = ?3)
            and month(t.task_date) = ?1
            and year(t.task_date) = ?2
            and day(t.task_date) = ?4""", nativeQuery = true)
    List<Object[]> getAllTaskOfMonthOfUserByDate(int month, int year, long code, long day);

    @Query(value = """
            select email from users
            where id not in
            (SELECT assigned_user_id
            FROM tasks
            where task_date = curdate()
            )
            and users.status = 1
                """ , nativeQuery = true)
    String[] getRemainingUserMail();

    @Query(value = """
            select  COALESCE( p.project_name, 'No Project') AS project_name, t.task_date,d.department_name,u2.name as manager_name, u.name,e.emp_id, t.task_title, t.task_description, t.minutes, t.billable
            from tasks t
            left join projects p on t.project_entity_id = p.id
            join users u on t.assigned_user_id = u.id
            join employee e on e.user_id = u.id
            join department d on e.department_entity_code = d.code
            LEFT JOIN users u2 ON u.manager = u2.id
            where month(t.task_date) = ?1
            and year(t.task_date) = ?2
            order by p.project_name,t.task_date,u.name
            """,nativeQuery = true)
    List<Object[]> getAllMonthlyProjectTask(int month , int year);

    @Query(value = """
            SELECT u.email
            FROM users u
            WHERE u.id NOT IN (
                SELECT t.assigned_user_id
                FROM tasks t
                WHERE t.task_date >= DATE_SUB(CURRENT_DATE(), INTERVAL 7 DAY)
                GROUP BY t.assigned_user_id
                HAVING SUM(t.minutes) > 2700
            )
            AND u.status = 1;
            """, nativeQuery = true)
    String[] getUserMailWorkedLessThan45HourWeekly();

    @Query(value = """
            select COALESCE( p.project_name, 'No Project') AS project_name,t.task_date,t.task_title,t.task_description,t.minutes,t.billable
                        from tasks t
                        left join projects p
                        on p.id=t.project_entity_id
                        where assigned_user_id = (select user_id from employee e where e.code = ?3)
                        and t.task_date between ?1 and ?2
            """,nativeQuery = true)
    List<Object[]> getAllTaskOfUserInRange(LocalDate from, LocalDate to, long code);
}
//            SELECT
//            concat(u.name,"-",e.emp_id) as name,
//            SUM(t.minutes) AS total_time,
//            t.billable,
//            DAY(t.task_date) AS date
//            FROM users u
//            INNER JOIN tasks t ON u.id = t.assigned_user_id
//            INNER JOIN employee e ON u.id = e.user_id
//            WHERE
//            MONTH(t.task_date) = ?1 AND YEAR(t.task_date) = ?2
//            GROUP BY
//            t.task_date, u.name, e.emp_id, t.billable