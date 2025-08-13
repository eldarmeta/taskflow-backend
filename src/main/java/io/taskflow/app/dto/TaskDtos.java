package io.taskflow.app.dto;
import io.taskflow.app.domain.TaskStatus; import jakarta.validation.constraints.*;
public class TaskCreateRequest { @NotBlank @Size(max=200) private String title; @Size(max=2000) private String description; @NotNull private Long assigneeId;
  public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
  public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
  public Long getAssigneeId(){return assigneeId;} public void setAssigneeId(Long assigneeId){this.assigneeId=assigneeId;}
}
public class TaskUpdateRequest { @Size(max=200) private String title; @Size(max=2000) private String description; private TaskStatus status; private Long assigneeId;
  public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
  public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
  public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus status){this.status=status;}
  public Long getAssigneeId(){return assigneeId;} public void setAssigneeId(Long assigneeId){this.assigneeId=assigneeId;}
}
public class TaskResponse { private Long id; private String title; private String description; private TaskStatus status; private Long assigneeId; private String assigneeEmail;
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
  public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
  public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus status){this.status=status;}
  public Long getAssigneeId(){return assigneeId;} public void setAssigneeId(Long assigneeId){this.assigneeId=assigneeId;}
  public String getAssigneeEmail(){return assigneeEmail;} public void setAssigneeEmail(String assigneeEmail){this.assigneeEmail=assigneeEmail;}
}
public class UserCreateRequest { @NotBlank @Email @Size(max=140) private String email; @NotBlank @Size(max=100) private String name;
  public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
  public String getName(){return name;} public void setName(String name){this.name=name;}
}
public class UserResponse { private Long id; private String email; private String name; private boolean active;
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
  public String getName(){return name;} public void setName(String name){this.name=name;}
  public boolean isActive(){return active;} public void setActive(boolean active){this.active=active;}
}