package com.api.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.api.common.ReflectionUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.util.unit.DataSize;
import org.springframework.util.unit.DataUnit;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.PathMatchConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.servlet.MultipartConfigElement;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Created by ace on 2017/9/8.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
    }

//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(new CustomInterceptor()) // 替换为你的拦截器
//                .addPathPatterns("/**") // 匹配所有路径
//                .excludePathPatterns("/v3/api-docs", "/swagger-ui/**", "/swagger-resources/**"); // 排除 Swagger 路径
//    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 匹配所有路径
                .allowedOrigins("*") // 允许所有来源
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允许的方法
                .allowedHeaders("*") // 允许的请求头
                .allowCredentials(true); // 允许携带 Cookie
    }

    private ArrayList<String> getExcludeCommonPathPatterns(){
        ArrayList<String> list = new ArrayList<>();
        String[] urls = {
                "/v3/api-docs",
                "/v2/api-docs",
                "/swagger-resources/**"
        };
        Collections.addAll(list,urls);
        return list;

    }

   /** 
   * @Description: 文件上传配置
   * @Param: [] 
   * @return: javax.servlet.MultipartConfigElement 
   * @Author: Mr.Wang 
   * @Date: 2018/7/25 
   */ 
    @Bean
    public MultipartConfigElement multipartConfigElement() {
        MultipartConfigFactory factory = new MultipartConfigFactory();
        //单个文件最大
        factory.setMaxFileSize(DataSize.of(100, DataUnit.MEGABYTES));
        /// 设置总上传数据总大小
        factory.setMaxRequestSize(DataSize.of(1000, DataUnit.MEGABYTES));
        return factory.createMultipartConfig();
    }

    @Bean
    public HttpMessageConverter<?> jacksonHttpMessageConverter() {
        List<MediaType> list = new ArrayList<>();
        list.add(MediaType.APPLICATION_PROBLEM_JSON);
        MappingJackson2HttpMessageConverter httpMessageConverter = new MappingJackson2HttpMessageConverter(new ObjectMapper());
        httpMessageConverter.setSupportedMediaTypes(list);
        return httpMessageConverter;
    }

    public HttpMessageConverter<String> stringHttpMessageConverters()
    {
        StringHttpMessageConverter stringHttpMessageConverter = new StringHttpMessageConverter();
        List<MediaType> list = new ArrayList<>();
        list.add(MediaType.ALL); // 只支持文本类型
        stringHttpMessageConverter.setSupportedMediaTypes(list);
        stringHttpMessageConverter.setDefaultCharset(Charset.forName("UTF-8"));
        return stringHttpMessageConverter;
    }

    public HttpMessageConverter fastJsonHttpMessageConverters()
    {
        FastJsonHttpMessageConverter fastConverter = new FastJsonHttpMessageConverter();
        List<MediaType> list = new ArrayList<>();
        list.add(MediaType.APPLICATION_JSON);
        list.add(MediaType.APPLICATION_JSON_UTF8);
//        list.add(MediaType.APPLICATION_PROBLEM_JSON_UTF8);
        list.add(MediaType.APPLICATION_STREAM_JSON);
//        list.add(MediaType.APPLICATION_PROBLEM_JSON);
//        list.add(MediaType.APPLICATION_PROBLEM_JSON);
        fastConverter.setSupportedMediaTypes(list);
        FastJsonConfig fastJsonConfig = new FastJsonConfig();
        fastJsonConfig.setSerializerFeatures(SerializerFeature.PrettyFormat);
        fastConverter.setFastJsonConfig(fastJsonConfig);
        fastConverter.setDefaultCharset(Charset.forName("UTF-8"));

        return fastConverter;
    }

    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.clear();
        converters.add(stringHttpMessageConverters());
//        converters.add(fastJsonHttpMessageConverters());
//        converters.add(jacksonHttpMessageConverter());
        // 自定义逻辑：条件选择转换器
        converters.add(new HttpMessageConverter<Object>() {
            @Override
            public boolean canRead(Class<?> clazz, MediaType mediaType) {
                return true;
            }

            @Override
            public boolean canWrite(Class<?> clazz, MediaType mediaType) {
                return true;
            }

            @Override
            public List<MediaType> getSupportedMediaTypes() {
                return Arrays.asList(MediaType.APPLICATION_JSON);
            }

            @Override
            public Object read(Class<?> clazz, HttpInputMessage inputMessage) throws IOException {
                try {
                    return JSON.parseObject(inputMessage.getBody(), clazz);
//                    // 判断是否为 /v3/api-docs 请求
//                    if ("/v3/api-docs".equals(inputMessage.getHeaders().getFirst("X-Request-URI"))) {
//                        // 使用 Jackson 解析
//                        return new ObjectMapper().readValue(inputMessage.getBody(), clazz);
//                    } else {
//                        // 使用 FastJSON 解析
//                        return JSON.parseObject(inputMessage.getBody(), clazz);
//                    }
                } catch (Exception e) {
                    // 捕获并记录异常
                    throw new IOException("Failed to parse input message: " + e.getMessage(), e);
                }
            }

            @Override
            public void write(Object o, MediaType contentType, HttpOutputMessage outputMessage)  throws IOException {
                try{
                    byte[] bytes = (byte[])o;
                    outputMessage.getBody().write(bytes);
                }catch (Exception ex) {
                    outputMessage.getBody().write(JSON.toJSONString(o).getBytes(StandardCharsets.UTF_8));
                }
            }
        });
    }
}
