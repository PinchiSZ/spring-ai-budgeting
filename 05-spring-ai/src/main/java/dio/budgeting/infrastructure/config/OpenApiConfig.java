package dio.budgeting.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI budgetingApi() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("Spring AI Budgeting API")
                                .description("""
                                        API para gerenciamento de transações financeiras
                                        utilizando Spring Boot, Spring AI, Docker e MySQL.
                                        """)
                                .version("1.0")
                );
    }

}