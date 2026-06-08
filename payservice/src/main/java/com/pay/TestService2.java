package com.pay;

import okhttp3.*;

public class TestService2 {
    public static void main(String[] args) throws Exception{
        OkHttpClient client = new OkHttpClient().newBuilder()
                .build();
        MediaType mediaType = MediaType.parse("application/json");
        RequestBody body = RequestBody.create(mediaType, "{\r\n  \"username\": \"Snow001\",\r\n  \"password\": \"pa4raaccS\"\r\n}\r\n\r\n");
        Request request = new Request.Builder()
                .url("https://us-api.experian.com/oauth2/v1/token")
                .method("POST", body)
                .addHeader("client_id", "46et191AEASAJZ3jp2doFGMuywsCt56E")
                .addHeader("client_secret", "t5KbPnkavbcwoTkX")
                .addHeader("Content-Type", "application/json")
                .addHeader("Cookie", "incap_ses_130_1329592=dqwRQzvmf2b2F6o1GNvNAcqKf2cAAAAAR9QwIgRvnO/Jyrq+DZYpMQ==; incap_ses_350_1329592=am1SAH6nu0O9GzeUWHPbBCOYf2cAAAAARxVDuvteaT22zYzCVns4Ug==; incap_ses_641_1329592=ndbUQr7Afz07nhyNS0rlCHmOf2cAAAAAPEpHAaC/QGdS+6QxGO+UTA==; nlbi_1329592=BH2sOHtKDUFb2zm1j8gm+AAAAAA2vjvWvkDLVq1VzL/aFuAQ; visid_incap_1329592=1APegjc2QFCIKC0mHvW+QX5wf2cAAAAAQUIPAAAAAABoza1usez+ApL6gwEdxYHT")
                .build();
        Response response = client.newCall(request).execute();

        System.out.println(response.body().string());
    }
}
