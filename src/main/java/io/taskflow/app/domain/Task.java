package io.taskflow.app.domain;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="tasks")
public class Task {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false, length=200) private String title;
  @Column(length=2000) private String description;
  @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private TaskStatus status=TaskStatus.TODO;
  @ManyToOne(optional=false, fetch=FetchType.LAZY) @JoinColumn(name="assignee_id") private User assignee;
  @Column(nullable=false, updatable=false) private Instant createdAt=Instant.now();
  @Column private Instant updatedAt; @PreUpdate public void preUpdate(){this.updatedAt=Instant.now();}
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
  public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
  public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus status){this.status=status;}
  public User getAssignee(){return assignee;} public void setAssignee(User assignee){this.assignee=assignee;}
  public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
  public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant updatedAt){this.updatedAt=updatedAt;}
}