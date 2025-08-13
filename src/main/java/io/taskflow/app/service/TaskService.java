package io.taskflow.app.service;
import io.taskflow.app.domain.*; import io.taskflow.app.dto.*; import io.taskflow.app.mapper.TaskMapper; import io.taskflow.app.repository.*; import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class TaskService {
  private final TaskRepository tasks; private final UserRepository users;
  public TaskService(TaskRepository tasks, UserRepository users){this.tasks=tasks;this.users=users;}
  @Transactional public Task create(TaskCreateRequest req){ User a=users.findById(req.getAssigneeId()).orElseThrow(()->new IllegalArgumentException("Assignee not found: "+req.getAssigneeId())); Task t=TaskMapper.toEntity(req,a); return tasks.save(t);}
  @Transactional(readOnly=true) public Page<Task> list(TaskStatus status, Pageable pageable){ return status==null?tasks.findAll(pageable):tasks.findByStatus(status,pageable);}
  @Transactional(readOnly=true) public Task get(Long id){ return tasks.findById(id).orElseThrow(()->new IllegalArgumentException("Task not found: "+id)); }
  @Transactional public Task update(Long id, TaskUpdateRequest req){ Task t=get(id); if(req.getTitle()!=null)t.setTitle(req.getTitle()); if(req.getDescription()!=null)t.setDescription(req.getDescription()); if(req.getStatus()!=null)t.setStatus(req.getStatus());
    if(req.getAssigneeId()!=null){ User a=users.findById(req.getAssigneeId()).orElseThrow(()->new IllegalArgumentException("Assignee not found: "+req.getAssigneeId())); t.setAssignee(a);}
    return t; }
  @Transactional public void delete(Long id){ tasks.deleteById(id); }
}