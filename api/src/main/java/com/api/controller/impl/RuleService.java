//package com.api.controller.impl;
//
//import com.alibaba.fastjson.JSON;
//import com.api.controller.vo.MulAppResult;
//import com.api.controller.vo.OrderRequest;
//import org.kie.api.runtime.KieContainer;
//import org.kie.api.runtime.KieSession;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class RuleService {
//
//    @Autowired
//    private KieContainer kieContainer;
//
//    public String test(){
//        KieSession kieSession = kieContainer.newKieSession();
//
//        OrderRequest orderRequest= new OrderRequest();
//        orderRequest.setNum(2);
//        orderRequest.setOptType("100");
//
//        MulAppResult mulAppResult = new MulAppResult();
//        mulAppResult.setViewFLag(false);
//        kieSession.setGlobal("mulAppResult", mulAppResult);
//        kieSession.insert(orderRequest);
//        kieSession.fireAllRules();
//        kieSession.dispose();
//        return JSON.toJSONString(mulAppResult);
//    }
//
//}
