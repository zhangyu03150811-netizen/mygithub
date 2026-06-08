package com.api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.HeaderParameter;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.tags.Tag;
import org.springdoc.core.GroupedOpenApi;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@OpenAPIDefinition(
        info = @Info(
                title = "API Documentation",
                version = "2.0.3",
                description = "*********文档若有问题请及时提出，以便更好的提供服务************"
        ),
        servers = @Server(url = "http://94.74.106.175/api/app/", description = "API Gateway")
)
@Configuration
public class OpenApiConfig {
        @Bean
        public GroupedOpenApi userApiTest(){

                String[] paths = { "/**" };
                String[] packagedToMatch = { "com.api.appController" };
                return GroupedOpenApi.builder().group("APP_2.0.3")
                        .pathsToMatch(paths)
                        .addOpenApiCustomiser(openApi -> {
                                List<Tag> tags = openApi.getTags();
                                tags = tags.stream().sorted(Comparator.comparing(Tag::getDescription)).collect(Collectors.toList());
                                openApi.setTags(tags);
                        })
                        .addOperationCustomizer((operation, handlerMethod) -> {
                                return operation
                                        .addParametersItem(new HeaderParameter().required(true).name("country").example("EC").description("国家标识").schema(new StringSchema().description("EC-厄瓜多尔 MX-墨西哥 CL-智利")))
                                        .addParametersItem(new HeaderParameter().required(true).name("language").example("es").description("language").schema(new StringSchema().description("语言，全局变量")))
                                        .addParametersItem(new HeaderParameter().required(true).name("client-id").example("0001").description("client-id").schema(new StringSchema().description("盘号，全局变量")))
                                        .addParametersItem(new HeaderParameter().name("currentUserId").description("currentUserId").schema(new StringSchema().description("当前用户id，全局变量，登陆之后传")))
                                        .addParametersItem(new HeaderParameter().name("mulFlag").example("1").description("mulFlag").schema(new StringSchema().description("多贷标识，全局变量，如果是多贷包需要传1")))
                                        .addParametersItem(new HeaderParameter().name("token").description("token").schema(new StringSchema().description("token，全局变量，登陆之后传，登陆接口返回")));
                        })
                        .packagesToScan(packagedToMatch).build();
        }

//        @Bean
//        public GroupedOpenApi userApiApp(){
//                String[] paths = { "/**" };
//                String[] packagedToMatch = { "com.api.controller" };
//                return GroupedOpenApi.builder().group("用户模块1")
//                        .pathsToMatch(paths)
//                        .addOperationCustomizer((operation, handlerMethod) -> {
//                                return operation.addParametersItem(new HeaderParameter().name("groupCode").example("测试").description("集团code").schema(new StringSchema()._default("BR").name("groupCode").description("集团code")));
//                        })
//                        .packagesToScan(packagedToMatch).build();
//        }

//        @Bean
//        public GlobalOpenApiCustomizer orderGlobalOpenApiCustomizer() {
//                return openApi -> {
//                        // 全局添加鉴权参数
//                        if(openApi.getPaths()!=null){
//                                openApi.getPaths().forEach((s, pathItem) -> {
//                                        pathItem.readOperations().forEach(operation -> {
//                                                Parameter parameter = new io.swagger.v3.oas.models.parameters.Parameter();
//                                                parameter.setName("client-id");
//                                                parameter.setIn("header");
//                                                operation.addParametersItem(parameter);
////                                                operation.addSecurityItem(new SecurityRequirement().addList(HttpHeaders.AUTHORIZATION));
//                                        });
//                                });
//                        }
//
//                };
//        }
}
