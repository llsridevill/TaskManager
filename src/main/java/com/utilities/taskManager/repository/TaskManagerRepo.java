package com.utilities.taskManager.repository;

import com.utilities.taskManager.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface TaskManagerRepo extends JpaRepository<TaskEntity, Integer> {

    @Query(value = "SELECT * FROM TaskEntity WHERE taskName=?1", nativeQuery = true )
    TaskEntity getTaskByName(String taskName);

    @Query(value = "SELECT * FROM TaskEntity WHERE DATE(taskDueDate)= :dueDate", nativeQuery = true)
    List<TaskEntity> getTasksByDueDate(@Param("dueDate") String dueDate);
}
