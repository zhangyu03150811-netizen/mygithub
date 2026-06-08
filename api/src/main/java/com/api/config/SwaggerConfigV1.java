//package com.api.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
//import springfox.documentation.swagger.web.SwaggerResource;
//import springfox.documentation.swagger.web.SwaggerResourcesProvider;
//
//import java.util.ArrayList;
//import java.util.List;
//@Configuration
//public class SwaggerConfigV1 {
//
//    @Bean
//    @Primary
//    public SwaggerResourcesProvider swaggerResourcesProvider() {
//        return () -> {
//            List<SwaggerResource> resources = new ArrayList<>();
//            resources.add(createResource("API Documentation", "/api-docs", "1.0"));
//            return resources;
//        };
//    }
//
//    private SwaggerResource createResource(String name, String location, String version) {
//        SwaggerResource swaggerResource = new SwaggerResource();
//        swaggerResource.setName(name);
//        swaggerResource.setLocation(location);
//        swaggerResource.setSwaggerVersion(version);
//        return swaggerResource;
//    }
//}
