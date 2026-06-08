package com.api.common;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RequiredArgsConstructor
public class AppStore {
    private final ApplicationContext applicationContext;

    private static Map<String, ApiRunable> apiMap = new ConcurrentHashMap<>();

    public void loadApi(){
        String[] names = applicationContext.getBeanDefinitionNames();
        Class<?> type;
        for(String name : names){
            type = applicationContext.getType(name);
            for(Method m : type.getDeclaredMethods()){
                ApiMapping apiMapping = m.getAnnotation(ApiMapping.class);
                if(apiMapping != null){

                }
            }
        }
    }


    private void addItem(ApiMapping apiMapping, String beanName, Method method){
        ApiRunable apiRunable = new ApiRunable();
        apiRunable.apiName = apiMapping.value();
        apiRunable.targetMethod = method;
        apiRunable.targetName = beanName;
        apiMap.put(apiMapping.value(), apiRunable);
    }

    public ApiRunable findApiRunable(String apiName, String version){
        return apiMap.get(apiName + "_" + version);
    }

    @Data
    class ApiRunable {
        String apiName;
        String targetName;
        Object target;
        Method targetMethod;

        public Object run(Object ... args) throws InvocationTargetException, IllegalAccessException {
            if(target == null){
                target = applicationContext.getBean(targetName);
            }
            return targetMethod.invoke(targetMethod, args);
        }

    }

}
