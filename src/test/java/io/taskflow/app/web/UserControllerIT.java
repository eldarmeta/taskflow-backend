package io.taskflow.app.web;
import io.taskflow.app.TaskFlowApplication; import io.taskflow.app.dto.UserCreateRequest;
import org.junit.jupiter.api.BeforeAll; import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate; import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*; import org.testcontainers.containers.PostgreSQLContainer;
import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest(classes=TaskFlowApplication.class, webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControllerIT {
  static PostgreSQLContainer<?> postgres=new PostgreSQLContainer<>("postgres:16");
  @BeforeAll static void init(){ postgres.start(); System.setProperty("spring.datasource.url", postgres.getJdbcUrl()); System.setProperty("spring.datasource.username", postgres.getUsername()); System.setProperty("spring.datasource.password", postgres.getPassword()); }
  @LocalServerPort int port; @Autowired TestRestTemplate rest;
  @Test void createUserAndList(){ UserCreateRequest req=new UserCreateRequest(); req.setEmail("ituser@taskflow.local"); req.setName("IT User");
    ResponseEntity<String> created=rest.postForEntity("http://localhost:"+port+"/api/v1/users", req, String.class); assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    ResponseEntity<String> list=rest.getForEntity("http://localhost:"+port+"/api/v1/users", String.class); assertThat(list.getStatusCode()).isEqualTo(HttpStatus.OK); assertThat(list.getBody()).contains("ituser@taskflow.local"); }
}
