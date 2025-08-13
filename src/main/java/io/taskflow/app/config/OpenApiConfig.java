package io.taskflow.app.config;
import io.swagger.v3.oas.models.*; import io.swagger.v3.oas.models.info.Info; import org.springframework.context.annotation.*;
@Configuration public class OpenApiConfig {
  @Bean public OpenAPI openAPI(){
    return new OpenAPI().info(new Info().title("TaskFlow API").description("Clean, minimal endpoints for tasks and users.").version("v1"))
      .externalDocs(new ExternalDocumentation().description("Project README").url("https://example.com"));
  }
}