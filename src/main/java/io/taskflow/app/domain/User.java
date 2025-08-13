package io.taskflow.app.domain;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name = "users")
public class User {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false, unique=true, length=140) private String email;
  @Column(nullable=false, length=100) private String name;
  @Column(nullable=false) private boolean active=true;
  @Column(nullable=false, updatable=false) private Instant createdAt=Instant.now();
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
  public String getName(){return name;} public void setName(String name){this.name=name;}
  public boolean isActive(){return active;} public void setActive(boolean active){this.active=active;}
  public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
}