package com.pay;

import javax.net.ssl.*;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.*;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import okhttp3.*;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.util.EntityUtils;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.openssl.PEMKeyPair;
import org.bouncycastle.openssl.PEMParser;
import org.bouncycastle.pqc.crypto.util.PrivateKeyFactory;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.X509TrustManager;
import java.io.FileInputStream;
import java.io.FileReader;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Security;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.*;


public class TestService {
    private static final String HTTP = "http";
    private static final String HTTPS = "https";
    private static String token = "https://us-api.experian.com/oauth2/v1/token";
    private static String CEDU0102 = "https://mtls-api.experian.cl/cl/cr/cedu0102/v1/cedulas/estado/obtener";
    private static int connectTimeout = 60000;

    public static String postJsonWithHeader(String jsonStr, String url, Map<String, String> header) throws Exception {
        // 加载 PFX 文件到 KeyStore
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        char[] password = "u0mdwrvk".toCharArray(); // PFX 密码
        try (FileInputStream pfxFile = new FileInputStream("/Users/zhangyu/Documents/证书测试/api.buscredito.top/api.buscredito.top_tomcat/api.buscredito.top.pfx")) {
            keyStore.load(pfxFile, password);
        }

        // 3. 设置信任库（可以使用默认的系统信任库，也可以自定义）
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null); // 默认信任库

        // 创建 KeyManagerFactory 并初始化
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, password);

        // 创建 SSLContext，并设置 KeyManager
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(keyManagerFactory.getKeyManagers(), null, null);

        // 5. 创建 SSL 连接工厂
        SSLConnectionSocketFactory sslSocketFactory = new SSLConnectionSocketFactory(sslContext);

        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create();
        httpClientBuilder.setDefaultRequestConfig(RequestConfig.custom().build());

        Registry<ConnectionSocketFactory> registry = RegistryBuilder.<ConnectionSocketFactory>create()
                .register(HTTP, new PlainConnectionSocketFactory())
                .register(HTTPS, sslSocketFactory)
                .build();
        PoolingHttpClientConnectionManager cm = new PoolingHttpClientConnectionManager(registry);
        //在从连接池获取连接时，连接不活跃多长时间后需要进行一次验证，默认为5s
        cm.setValidateAfterInactivity(5*1000);
        cm.setMaxTotal(200); // 最大连接数

        CloseableHttpClient httpClient = httpClientBuilder
                .setSSLSocketFactory(sslSocketFactory)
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


    public static void main(String[] args) throws Exception {
        Map<String, String> header = new HashMap<>();
        header.put("client_id", "46et191AEASAJZ3jp2doFGMuywsCt56E");
        header.put("client_secret", "t5KbPnkavbcwoTkX");

        Map<String, Object> tokenMap = new HashMap<>();
        tokenMap.put("username", "Snow001");
        tokenMap.put("password", "pa4raaccS");

        String result = postJsonWithHeader(JSON.toJSONString(tokenMap), token, header);
        System.out.println(result);

        JSONObject jsonObject = JSON.parseObject(result);

        Map<String, String> header1 = new HashMap<>();
//        header1.put("Authorization",  "Bearer eyJraWQiOiJGSmpTMXJQQjdJODBHWjgybmNsSlZPQkF3V3B3ZTVYblNKZUdSZHdpcEY2IiwidHlwIjoiSldUIiwiYWxnIjoiUlMyNTYifQ.eyJGaXJzdE5hbWUiOiJKYW1lcyIsIkxhc3ROYW1lIjoiU29ueSIsIkVtYWlsIjoiamFtZXNAZnVlZ29wYXkuY29tIiwiaWF0IjoxNzM2NDE5Njk2LCJleHAiOjE3MzY0MjE0OTYsImlzcyI6IkVYUEVSSUFOIiwic3ViIjoiU25vdzAwMSIsImp0aSI6IjU0MDg1MWI2LTQ5NDMtNDFkNy1iNDUwLTE0NzJjY2YwZjVlYSJ9.h3bcDBjR04kRrIJM2yykuCcbOC80pHuqfRt0_hyoXP4SBEwaUP03PFmsaBCrBSTXvf5t_xgg9otN-ek07wHFtpmXD5SB4ZQmdxYWKrxDUBLCxasxDRKwG5JRv8SF4_l0OhfKEmu1urS-_Hi6Z_IjHS67ltTl-M5iG4u-NrQbU-ArZryiNSFFvkxWsRLI637pi112pFNCV_6NBsUBb2O-PeCeMX_YBa6L7UItdxtqod3JZt6lTYxm4gj9Vd6enCOKFejSVGTqkZsw81W-RmGSbtCxchGg_QVG_6hggf8ADpiKnk1OwEDQLij06bsakxyvCPVZTCj1nrqeUwX7J6QtIg");
        header1.put("Authorization",  "Bearer " + jsonObject.getString("access_token"));

        Map<String, Object> tokenMap1 = new HashMap<>();
        tokenMap1.put("rut", "180521690");
        tokenMap1.put("serie", "522886621");

        String result1 = postJsonWithHeader(JSON.toJSONString(tokenMap1), CEDU0102, header1);
        System.out.println(result1);


        System.exit(0);
    }

}
