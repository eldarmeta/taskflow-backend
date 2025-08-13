package io.taskflow.app.repository;
import io.taskflow.app.domain.*; import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface TaskRepository extends JpaRepository<Task, Long> {
  Page<Task> findByStatus(TaskStatus status, Pageable pageable);
  Page<Task> findByAssignee(User assignee, Pageable pageable);
}