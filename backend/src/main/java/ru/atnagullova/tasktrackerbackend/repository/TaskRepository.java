package ru.atnagullova.tasktrackerbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.atnagullova.tasktrackerbackend.entity.Task;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findAllByUser_Id(Long id);

    @Query("""
    SELECT task  FROM Task task
    WHERE task.user.id IN :userIds
    AND (
        task.done = false 
            OR (
                task.done = true AND task.whenTaskDone >= :from AND task.whenTaskDone < :to
                )
        )    
    """)
    List<Task> findTasksForReport(@Param("userIds") List<Long> userIds,
                                  @Param("from") LocalDateTime from,
                                  @Param("to") LocalDateTime to);

}
