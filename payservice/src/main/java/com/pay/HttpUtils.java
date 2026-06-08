package com.pay;

import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.entity.mime.content.StringBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.util.EntityUtils;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.*;

/**
 *  http请求工具类
 *
 * @author hewei
 * @date 2019-12-17
 */
@Slf4j
public class HttpUtils {
    private static final String HTTP = "http";
    private static final String HTTPS = "https";
    private static SSLConnectionSocketFactory sslsf = null;
    private static PoolingHttpClientConnectionManager cm = null;
    private static SSLContextBuilder builder = null;

    private static int connectTimeout = 60000;

    static {
        try {
            builder = new SSLContextBuilder();
            builder.loadTrustMaterial(null, new TrustStrategy() {
                public boolean isTrusted(java.security.cert.X509Certificate[] x509Certificates, String s) throws java.security.cert.CertificateException {
                    return true;
                }
            });
            // "SSLv2Hello", "SSLv3", "TLSv1",
            sslsf = new SSLConnectionSocketFactory(builder.build(), new String[]{"TLSv1.2"}, null, NoopHostnameVerifier.INSTANCE);

            Registry<ConnectionSocketFactory> registry = RegistryBuilder.<ConnectionSocketFactory>create()
                    .register(HTTP, new PlainConnectionSocketFactory())
                    .register(HTTPS, sslsf)
                    .build();
            cm = new PoolingHttpClientConnectionManager(registry);
            //在从连接池获取连接时，连接不活跃多长时间后需要进行一次验证，默认为5s
            cm.setValidateAfterInactivity(5*1000);
            cm.setMaxTotal(200); // 最大连接数
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception{
        Map<String, String> header = new HashMap<>();
        header.put("client_id", "46et191AEASAJZ3jp2doFGMuywsCt56E");
        header.put("client_secret", "t5KbPnkavbcwoTkX");

        Map<String, Object> tokenMap = new HashMap<>();
        tokenMap.put("username", "Snow001");
        tokenMap.put("password", "pa4raaccS");
       String str = postJsonWithHeader(JSON.toJSONString(tokenMap), "https://us-api.experian.com/oauth2/v1/token", header);
        System.out.println(str);
    }

    public static String postJsonWithHeader(String jsonStr, String url, Map<String, String> header) throws Exception {
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();

        RequestConfig requestConfig = RequestConfig.custom()
                .setSocketTimeout(connectTimeout)
                .setConnectTimeout(connectTimeout)
                .setConnectionRequestTimeout(connectTimeout).build();

        HttpPost post = new HttpPost(url);

        Set<Map.Entry<String, String>> headerSet = header.entrySet();
        for(Map.Entry<String, String> entry : headerSet ){
            post.addHeader(entry.getKey(), entry.getValue());
        }


        StringEntity entity = new StringEntity(jsonStr, "UTF-8");
        entity.setContentType("application/json");
//        entity.setContentEncoding("UTF-8");
        post.setEntity(entity);
        post.setConfig(requestConfig);
        CloseableHttpResponse response = httpClient.execute(post);
        HttpEntity httpEntity = response.getEntity();
        String result = EntityUtils.toString(httpEntity, "UTF-8");
        return result;
    }

    public static String postJson(String jsonStr, String url) throws Exception {
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();

        RequestConfig requestConfig = RequestConfig.custom()
                .setSocketTimeout(connectTimeout)
                .setConnectTimeout(connectTimeout)
                .setConnectionRequestTimeout(connectTimeout).build();

        HttpPost post = new HttpPost(url);
        StringEntity entity = new StringEntity(jsonStr, "UTF-8");
        entity.setContentType("application/json");
        entity.setContentEncoding("UTF-8");
        post.setEntity(entity);
        post.setConfig(requestConfig);
        CloseableHttpResponse response = httpClient.execute(post);
        HttpEntity httpEntity = response.getEntity();
        String result = EntityUtils.toString(httpEntity, "UTF-8");
        return result;
    }

    public static String putJson(String jsonStr, String url) {
        try{
            HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
            httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
            CloseableHttpClient httpClient = httpClientBuilder
                    .setSSLSocketFactory(sslsf)
                    .setConnectionManager(cm)
                    .setConnectionManagerShared(true)
                    .build();

            RequestConfig requestConfig = RequestConfig.custom()
                    .setSocketTimeout(connectTimeout)
                    .setConnectTimeout(connectTimeout)
                    .setConnectionRequestTimeout(connectTimeout).build();

            HttpPut post = new HttpPut(url);
            StringEntity entity = new StringEntity(jsonStr, "UTF-8");
            entity.setContentType("application/json");
            entity.setContentEncoding("UTF-8");
            post.setEntity(entity);
            post.setConfig(requestConfig);
            CloseableHttpResponse response = httpClient.execute(post);
            HttpEntity httpEntity = response.getEntity();
            String result = EntityUtils.toString(httpEntity, "UTF-8");
            return result;
        }catch (Exception ex){
            ex.printStackTrace();
        }
        return "";
    }

    public static String postForRazorpay(String jsonStr, String url, String auth) throws Exception {
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();
        HttpPost post = new HttpPost(url);
        post.addHeader("Authorization", auth);
        post.addHeader("User-Agent", "Razorpay/v1 JAVASDK/1.3.8 Java/" + System.getProperty("java.version"));
        StringEntity entity = new StringEntity(jsonStr, "UTF-8");
        entity.setContentType("application/json");
        entity.setContentEncoding("UTF-8");
        post.setEntity(entity);
        CloseableHttpResponse response = httpClient.execute(post);
        log.info("HttpClient,error status code :{}",response.getStatusLine().getStatusCode());
//        if (response.getStatusLine().getStatusCode() != 200) {
//            post.abort();
//            throw new RuntimeException("HttpClient,error status code :" + response.getStatusLine().getStatusCode());
//        }
        HttpEntity httpEntity = response.getEntity();
        String result = EntityUtils.toString(httpEntity, "UTF-8");
        return result;
    }

    public static String httpPost(String url, Map<String, Object> params) throws Exception {
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();
        HttpPost post = new HttpPost(url);
        post.setHeader("Content-type", "application/x-www-form-urlencoded");
        List<NameValuePair> nameValuePairs = new ArrayList<>();
        for (Iterator iterator = params.keySet().iterator(); iterator.hasNext(); ) {
            String name = (String) iterator.next();
            String value = String.valueOf(params.get(name));
            nameValuePairs.add(new BasicNameValuePair(name, value));
        }
        if (nameValuePairs != null && nameValuePairs.size() > 0) {
            post.setEntity(new UrlEncodedFormEntity(nameValuePairs, "UTF-8"));
        }
        CloseableHttpResponse response = httpClient.execute(post);
        if (response.getStatusLine().getStatusCode() != 200) {
            post.abort();
            throw new RuntimeException("HttpClient,error status code :" + response.getStatusLine().getStatusCode());
        }
        HttpEntity httpEntity = response.getEntity();
        String result = null;
        if (httpEntity != null) {
            result = EntityUtils.toString(httpEntity, "utf-8");
            EntityUtils.consume(httpEntity);
            response.close();
        }
        return result;
    }

    public static String httpPostFormData(String url, Map<String, Object> params) throws Exception {
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();
        HttpPost post = new HttpPost(url);
//        post.setHeader("Content-type", "multipart/form-data");
        List<NameValuePair> nameValuePairs = new ArrayList<>();
        for (Iterator iterator = params.keySet().iterator(); iterator.hasNext(); ) {
            String name = (String) iterator.next();
            String value = String.valueOf(params.get(name));
            nameValuePairs.add(new BasicNameValuePair(name, value));
        }
        if (nameValuePairs != null && nameValuePairs.size() > 0) {
            post.setEntity(new UrlEncodedFormEntity(nameValuePairs, "UTF-8"));
        }
        CloseableHttpResponse response = httpClient.execute(post);
        if (response.getStatusLine().getStatusCode() != 200) {
            post.abort();
            throw new RuntimeException("HttpClient,error status code :" + response.getStatusLine().getStatusCode());
        }
        HttpEntity httpEntity = response.getEntity();
        String result = null;
        if (httpEntity != null) {
            result = EntityUtils.toString(httpEntity, "gbk");
            EntityUtils.consume(httpEntity);
            response.close();
        }
        return result;
    }

    public static String httpGet(String url, Map<String, Object> params) throws Exception {
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();

        url = getUrlParams(url, params);
        HttpGet httpGet = new HttpGet(url);
        CloseableHttpResponse response = httpClient.execute(httpGet);
        int statusCode = response.getStatusLine().getStatusCode();
        if (statusCode != 200) {
            httpGet.abort();
            throw new RuntimeException("HttpClient,error status code :" + statusCode);
        }
        HttpEntity entity = response.getEntity();
        String result = null;
        if (entity != null) {
            result = EntityUtils.toString(entity, "utf-8");
            EntityUtils.consume(entity);
            response.close();
        }
        return result;
    }
    public static String getForRazorpay(String url, Map<String, Object> params, String auth) throws Exception {
        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();

        url = getUrlParams(url, params);
        HttpGet httpGet = new HttpGet(url);
        httpGet.addHeader("Authorization", auth);
        httpGet.addHeader("User-Agent", "Razorpay/v1 JAVASDK/1.3.8 Java/" + System.getProperty("java.version"));
        CloseableHttpResponse response = httpClient.execute(httpGet);
        int statusCode = response.getStatusLine().getStatusCode();
        if (statusCode != 200) {
            httpGet.abort();
            throw new RuntimeException("HttpClient,error status code :" + statusCode);
        }
        HttpEntity entity = response.getEntity();
        String result = null;
        if (entity != null) {
            result = EntityUtils.toString(entity, "utf-8");
            EntityUtils.consume(entity);
            response.close();
        }
        return result;
    }

    private static String getUrlParams(String url, Map<String, Object> params) throws IOException {
        if (params != null && !params.isEmpty()) {
            List<NameValuePair> nvps = new ArrayList<>(params.size());
            for (String key : params.keySet()) {
                nvps.add(new BasicNameValuePair(key, params.get(key).toString()));
            }
            url += "?" + EntityUtils.toString(new UrlEncodedFormEntity(nvps), "UTF-8");
        }
        return url;
    }

    public static String postWithImg(String url, Map<String, File> fileMap, Map<String, String> paramMap) throws Exception{

        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());
        CloseableHttpClient httpclient = httpClientBuilder
                .setSSLSocketFactory(sslsf)
                .setConnectionManager(cm)
                .setConnectionManagerShared(true)
                .build();

        RequestConfig requestConfig = RequestConfig.custom()
                .setSocketTimeout(connectTimeout)
                .setConnectTimeout(connectTimeout)
                .setConnectionRequestTimeout(connectTimeout).build();
        try {

            HttpEntity reqEntity = getHttpEntity(fileMap, paramMap);

            HttpPost post = new HttpPost(url);

            post.setEntity(reqEntity);
            post.setConfig(requestConfig );

            CloseableHttpResponse response = httpclient.execute(post);
            try {
                Integer code = response.getStatusLine().getStatusCode();
                if(code == 413){
                    throw new Exception("请求大小超过了2MB限制");
                }
                if(code == 500){
                    throw new Exception("FaceId服务器内部错误");
                }
                HttpEntity resEntity = response.getEntity();
                if (resEntity != null) {
                    System.out.println("Response content length: " + resEntity.getContentLength());
                }

                String result = EntityUtils.toString(resEntity, "UTF-8");
                // HTTP响应内容处理
//                Map<String, String> map = new HashMap<String, String>();
//                map.put("requestUrl", post.getURI().toString());
//                map.put("requestMethod", post.getMethod());
//                map.put("requestTime", DateUtils.format(new Date(), ""));
//                map.put("requestHeaders", getHeaders(response.getAllHeaders()));
//                map.put("responseStatus", code + "");
//                map.put("responseBody", result);
//                map.put("responseTime", DateUtils.format(new Date(), ""));
//                map.put("responseHeaders", getHeaders(response.getAllHeaders()));

                EntityUtils.consume(resEntity);
                return result;
            } finally {
                response.close();
            }
        }catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            try {
                httpclient.close();
            } catch (IOException e) {
                e.printStackTrace();
                log.error("httpClient关闭失败");
            }
        }
    }

    public static HttpEntity getHttpEntity(Map<String, File> fileMap, Map<String, String> paramMap) throws UnsupportedEncodingException {
        if(fileMap != null){
            MultipartEntityBuilder builder = MultipartEntityBuilder.create();
            Iterator<Map.Entry<String, File>> it = fileMap.entrySet().iterator();
            while(it.hasNext()){
                Map.Entry<String, File> entry = it.next();
                FileBody file = new FileBody(entry.getValue());
                builder.addPart(entry.getKey(), file);
            }

            Iterator<Map.Entry<String, String>> itStr = paramMap.entrySet().iterator();
            while(itStr.hasNext()){
                Map.Entry<String, String> entryParam = itStr.next();
                StringBody comment = new StringBody(entryParam.getValue(), Charset.forName("UTF-8"));
                builder.addPart(entryParam.getKey(), comment);
            }
            return builder.build();
        } else {
            List<NameValuePair> params = new ArrayList<NameValuePair>();

            Iterator<Map.Entry<String, String>> itStr = paramMap.entrySet().iterator();
            while(itStr.hasNext()){
                Map.Entry<String, String> entryParam = itStr.next();
                params.add(new BasicNameValuePair(entryParam.getKey(), entryParam.getValue()));
            }

            return  new UrlEncodedFormEntity(params, "UTF-8");
        }
    }
    public static void deleteLocalImg(Map<String, File> fileMap){
        try{
            Set<String> fileKeySet = fileMap.keySet();
            for(String key : fileKeySet){
                File file = fileMap.get(key);
//                File fileParent = file.getParentFile();
                file.delete();
//                fileParent.delete();
            }
        }catch(Exception ex){
            ex.printStackTrace();
            log.error("删除本地文件失败");
        }
    }

    /**
     * 获取通信头部信息
     *
     * @param headers 数组
     * @return 响应数据
     */
    private static String getHeaders(Header... headers) {
        StringBuffer headerstr = new StringBuffer();
        if (headers != null && headers.length > 0) {
            for (Header header : headers) {
                headerstr.append(header.getName());
                headerstr.append("→");
                headerstr.append(header.getValue());
                headerstr.append("|");
            }
        }
        return headerstr.toString();
    }

}
