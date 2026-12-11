package com.chenmeng.project.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;


/**
 * Knife4j / springdoc 接口文档配置
 * 访问路径：http://localhost:7529/api/doc.html
 *
 * @author chenmeng
 * @date 2023/06/20
 */
@Configuration
@Profile("dev")
public class Knife4jConfig {

    @Bean
    public OpenAPI defaultOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("project-backend")
                        .description("后端接口项目文档")
                        .version("1.0"));
    }

    @Bean
    public GroupedOpenApi defaultGroupedOpenApi() {
        return GroupedOpenApi.builder()
                .group("default")
                // 指定 Controller 扫描包路径
                .packagesToScan("com.chenmeng.project.controller")
                .pathsToMatch("/**")
                .build();
    }
}
