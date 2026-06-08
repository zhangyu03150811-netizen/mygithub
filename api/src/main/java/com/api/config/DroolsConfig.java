//package com.api.config;
//
//import org.kie.api.KieServices;
//import org.kie.api.builder.KieFileSystem;
//import org.kie.api.builder.KieRepository;
//import org.kie.api.builder.KieScanner;
//import org.kie.api.builder.ReleaseId;
//import org.kie.api.runtime.KieContainer;
//import org.kie.api.runtime.KieSession;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cloud.context.config.annotation.RefreshScope;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
////@Configuration
//public class DroolsConfig {
//
//    @Bean
//    public KieServices kieServices() {
//        return KieServices.Factory.get();
//    }
//
//    @Bean
//    public KieFileSystem kieFileSystem(KieServices kieServices) {
//        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
//        kieFileSystem.write(kieServices.getResources().newClassPathResource("appRules.drl"));
////        kieFileSystem.write("src/main/resources/rules.drl", drlContent);
//        return kieFileSystem;
//    }
//
//    @Bean
//    public KieContainer kieContainer(KieServices kieServices, KieFileSystem kieFileSystem) {
//        kieServices.newKieBuilder(kieFileSystem).buildAll();
//        KieRepository kieRepository = kieServices.getRepository();
//        ReleaseId releaseId = kieRepository.getDefaultReleaseId();
//        return kieServices.newKieContainer(releaseId);
//    }
//
////    @Bean
////    public KieSession kieSession(KieContainer kieContainer) {
////        return kieContainer.newKieSession();
////    }
//
//}
