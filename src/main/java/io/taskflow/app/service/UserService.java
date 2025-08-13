package io.taskflow.app.service;
import io.taskflow.app.domain.User; import io.taskflow.app.dto.UserCreateRequest; import io.taskflow.app.mapper.UserMapper; import io.taskflow.app.repository.UserRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class UserService {
  private final UserRepository users; public UserService(UserRepository users){this.users=users;}
  @Transactional public User create(UserCreateRequest req){ users.findByEmail(req.getEmail()).ifPresent(u->{throw new IllegalArgumentException("Email already exists: "+req.getEmail());}); return users.save(UserMapper.toEntity(req)); }
  @Transactional(readOnly=true) public List<User> list(){ return users.findAll(); }
}