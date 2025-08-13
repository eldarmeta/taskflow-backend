package io.taskflow.app.mapper;
import io.taskflow.app.domain.User; import io.taskflow.app.dto.*;
public class UserMapper {
  public static User toEntity(UserCreateRequest req) { User u=new User(); u.setEmail(req.getEmail()); u.setName(req.getName()); return u; }
  public static UserResponse toResponse(User user) { UserResponse r=new UserResponse(); r.setId(user.getId()); r.setEmail(user.getEmail()); r.setName(user.getName()); r.setActive(user.isActive()); return r; }
}