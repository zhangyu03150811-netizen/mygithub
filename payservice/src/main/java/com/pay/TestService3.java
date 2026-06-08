package com.pay;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class TestService3 {
    private static String LOGIN = "https://banking.sandbox.prometeoapi.com/login/";
    private static String ACCOUNT = "https://banking.sandbox.prometeoapi.com/account/";
    private static String PREPROCESS = "https://banking.sandbox.prometeoapi.com/transfer/preprocess";



    public static void main(String[] args)  throws Exception {
        Map<String,String> header = new HashMap<>();
        header.put("X-API-KEY", "WD8pMopkerWsngEs894zwlBTVFcRCHqmociU5UaTSiPBHxjZWL2nygUe8oMekFgx");
        Map<String, Object > tokenMap = new HashMap<>();
        tokenMap.put("provider", "test");
        tokenMap.put("username", "12345");
        tokenMap.put("password", "gfdsa");
        String result = OkHttpUtils.postFormObject(LOGIN, header, tokenMap);
        System.out.println(result);

        /**
         * {
         *     "status": "success",
         *     "accounts": [
         *         {
         *             "id": "12345",
         *             "name": "Test Account 1",
         *             "number": "12345678",
         *             "branch": "",
         *             "currency": "UYU",
         *             "balance": 21000
         *         },
         *         {
         *             "id": "12346",
         *             "name": "Test Account 2",
         *             "number": "87654321",
         *             "branch": "",
         *             "currency": "USD",
         *             "balance": 12000
         *         }
         *     ]
         * }
         */
        JSONObject jsonObject = JSON.parseObject(result);
//        Map<String, Object> accountMap = new HashMap<>();
//        accountMap.put("key", jsonObject.getString("key"));
//        String resultAccount = OkHttpUtils.getWithMap(ACCOUNT, accountMap, header);
//        System.out.println(resultAccount);

        Map<String, Object> processMap = new HashMap<>();
//        processMap.put("provider", "test");
        processMap.put("origin_account", "87654321");
        processMap.put("destination_institution", "0");
        processMap.put("destination_account", "0170361820000003314814");
        processMap.put("currency", "USD");
        processMap.put("amount", "100");
        processMap.put("concept", "cdcdcdcd");
//        processMap.put("authorization_device_number", "01");


        processMap.put("destination_owner_name", "Chi Ya Ting");
        processMap.put("branch", "2");
//        processMap.put("destination_account_type", "");
//        processMap.put("document_number", "");
//        processMap.put("document_type", "");
//        processMap.put("reason", "");
//        processMap.put("origin_holder", "");
//        processMap.put("origin_cuit", "");
//        processMap.put("origin_cvu", "");
//        processMap.put("destination_cuit", "");
//        processMap.put("voucher_id", "");
        System.out.println(JSON.toJSONString(processMap));
        String url = PREPROCESS + "?key=" + jsonObject.getString("key");
        System.out.println(url);
        String resultProcess = OkHttpUtils.postFormObject(url, header, processMap);

        System.out.println(resultProcess);

        System.exit(0);


    }
}
