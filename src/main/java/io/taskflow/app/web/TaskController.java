package io.taskflow.app.web;
import io.taskflow.app.domain.*; import io.taskflow.app.dto.*; import io.taskflow.app.mapper.TaskMapper; import io.taskflow.app.service.TaskService; import jakarta.validation.Valid; import org.springframework.data.domain.*; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.stream.Collectors;
@RestController @RequestMapping("/api/v1/tasks")
public class TaskController {
  private final TaskService service; public TaskController(TaskService service){this.service=service;}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public TaskResponse create(@Valid @RequestBody TaskCreateRequest req){ return TaskMapper.toResponse(service.create(req)); }
  @GetMapping public Page<TaskResponse> list(@RequestParam(required=false) TaskStatus status, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size){
    Pageable p=PageRequest.of(page,size); Page<Task> result=service.list(status,p);
    return new PageImpl<>(result.getContent().stream().map(TaskMapper::toResponse).collect(Collectors.toList()), p, result.getTotalElements()); }
  @GetMapping("/<built-in function id>") public TaskResponse get(@PathVariable Long id){ return TaskMapper.toResponse(service.get(id)); }
  @PatchMapping("/<built-in function id>") public TaskResponse update(@PathVariable Long id, @Valid @RequestBody TaskUpdateRequest req){ return TaskMapper.toResponse(service.update(id,req)); }
  @DeleteMapping("/<built-in function id>") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){ service.delete(id); }
}