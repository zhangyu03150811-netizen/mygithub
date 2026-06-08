//package com.api.config;
//
//import com.github.xiaoymin.swaggerbootstrapui.annotations.EnableSwaggerBootstrapUI;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import springfox.documentation.builders.ApiInfoBuilder;
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.builders.RequestParameterBuilder;
//import springfox.documentation.service.ApiInfo;
//import springfox.documentation.service.ParameterType;
//import springfox.documentation.service.RequestParameter;
//import springfox.documentation.service.Server;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.HashSet;
//import java.util.List;
//
//@Configuration // 标明是配置类
//@EnableSwagger2
//@EnableSwaggerBootstrapUI
//public class SwaggerConfig {
//
//    @Bean
//    public Docket createRestApi() {
//        // 定义全局请求参数
//        List<RequestParameter> globalRequestParameters = Arrays.asList(
//                new RequestParameterBuilder()
//                        .name("token") // 参数名称
//                        .description("用户认证Token") // 参数描述
//                        .required(true) // 是否为必填参数
//                        .in(ParameterType.HEADER) // 参数位置：header、query、path 等
//                        .build(),
//                new RequestParameterBuilder()
//                        .name("language")
//                        .description("语言区域（例如：en_US, zh_CN）")
//                        .required(true)
//                        .in(ParameterType.HEADER)
//                        .build(),
//                new RequestParameterBuilder()
//                        .name("client-id")
//                        .description("盘号")
//                        .required(true)
//                        .in(ParameterType.HEADER)
//                        .build()
//        );
//
//
//
//        return new Docket(DocumentationType.SWAGGER_2)  // DocumentationType.SWAGGER_2 固定的，代表swagger2
////                .groupName("分布式任务系统") // 如果配置多个文档的时候，那么需要配置groupName来分组标识
//                .apiInfo(apiInfo()) // 用于生成API信息
//                .host("111.111.111")
//                .pathMapping("/document")
//                .globalRequestParameters(globalRequestParameters)
//                .consumes(new HashSet<>())
//                .select() // select()函数返回一个ApiSelectorBuilder实例,用来控制接口被swagger做成文档
//                .apis(RequestHandlerSelectors.basePackage("com.api.controller")) // 用于指定扫描哪个包下的接口
//                .paths(PathSelectors.any())// 选择所有的API,如果你想只为部分API生成文档，可以配置这里
//                .build();
//    }
//
//    /**
//     * 用于定义API主界面的信息，比如可以声明所有的API的总标题、描述、版本
//     * @return
//     */
//    private ApiInfo apiInfo() {
//        return new ApiInfoBuilder()
//                .title("XX项目API") //  可以用来自定义API的主标题
//                .description("XX项目SwaggerAPI管理") // 可以用来描述整体的API
//                .termsOfServiceUrl("") // 用于定义服务的域名
//                .version("1.0") // 可以用来定义版本。
//                .build(); //
//    }
//
//}
