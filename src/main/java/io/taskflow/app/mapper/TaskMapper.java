package io.taskflow.app.mapper;
import io.taskflow.app.domain.*; import io.taskflow.app.dto.*;
public class TaskMapper {
  public static Task toEntity(TaskCreateRequest req, User assignee) { Task t=new Task(); t.setTitle(req.getTitle()); t.setDescription(req.getDescription()); t.setAssignee(assignee); return t; }
  public static TaskResponse toResponse(Task task) {
    TaskResponse r=new TaskResponse(); r.setId(task.getId()); r.setTitle(task.getTitle()); r.setDescription(task.getDescription()); r.setStatus(task.getStatus());
    if(task.getAssignee()!=null){ r.setAssigneeId(task.getAssignee().getId()); r.setAssigneeEmail(task.getAssignee().getEmail()); }
    return r; }
}