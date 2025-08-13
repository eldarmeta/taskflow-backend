package io.taskflow.app.web;
import io.taskflow.app.dto.*; import io.taskflow.app.mapper.UserMapper; import io.taskflow.app.service.UserService; import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/v1/users")
public class UserController {
  private final UserService service; public UserController(UserService service){this.service=service;}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public UserResponse create(@Valid @RequestBody UserCreateRequest req){ return UserMapper.toResponse(service.create(req)); }
  @GetMapping public List<UserResponse> list(){ return service.list().stream().map(UserMapper::toResponse).toList(); }
}