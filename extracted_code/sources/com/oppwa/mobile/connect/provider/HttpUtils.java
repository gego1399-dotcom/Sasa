package com.oppwa.mobile.connect.provider;

import A.B;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.adjust.sdk.Constants;
import com.huawei.hms.framework.common.ContainerUtils;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.utils.Logger;
import com.oppwa.mobile.connect.utils.StringUtils;
import j$.net.URLEncoder;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class HttpUtils {
    public static InputStream a(String str, Map<String, String> map) throws Exception {
        return b(a(str), map);
    }

    public static InputStream b(HttpsURLConnection httpsURLConnection, Map<String, String> map) throws Exception {
        String f6;
        httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        httpsURLConnection.setRequestProperty("Accept", "application/json");
        if (map == null) {
            a(httpsURLConnection);
        } else {
            a(httpsURLConnection, map);
        }
        int responseCode = httpsURLConnection.getResponseCode();
        if (responseCode == 200) {
            return httpsURLConnection.getInputStream();
        }
        try {
            f6 = new JSONObject(StringUtils.inputStreamToString(httpsURLConnection.getErrorStream())).getString("result");
        } catch (JSONException unused) {
            f6 = j0.f.f(responseCode, "response code ");
        }
        throw new Exception(f6);
    }

    public static Bitmap downloadBitmap(String str) throws Exception {
        HttpsURLConnection httpsURLConnection;
        try {
            httpsURLConnection = a(str);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(httpsURLConnection.getInputStream());
                httpsURLConnection.disconnect();
                return decodeStream;
            } catch (Throwable th2) {
                th = th2;
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public static String getBaseUrl(Connect.ProviderMode providerMode) {
        return providerMode == Connect.ProviderMode.LIVE ? "https://eu-prod.oppwa.com" : "https://eu-test.oppwa.com";
    }

    public static InputStream makeRequest(Connect.ProviderMode providerMode, String str, Map<String, String> map, String str2) throws Exception {
        HttpsURLConnection a2 = a(providerMode, str);
        InputStream b7 = b(a2, map);
        a(str2, a2);
        return b7;
    }

    public static Boolean sendCallbackRequestToPaypipe(String str, String str2) {
        try {
            HttpsURLConnection a2 = a(str);
            a(a2);
            return a(a2, str2);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public static String sendPostRequest(String str) throws Exception {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
        httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        httpsURLConnection.setRequestMethod("POST");
        if (httpsURLConnection.getResponseCode() < 400) {
            return StringUtils.inputStreamToString(httpsURLConnection.getInputStream());
        }
        throw new Exception(StringUtils.inputStreamToString(httpsURLConnection.getErrorStream()));
    }

    public static StringBuilder a(Map<String, String> map) throws Exception {
        if (map == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : map.keySet()) {
            if (sb2.length() > 0) {
                sb2.append(ContainerUtils.FIELD_DELIMITER);
            }
            sb2.append(str);
            sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb2.append(URLEncoder.encode(map.get(str), Constants.ENCODING));
        }
        return sb2;
    }

    private static HttpsURLConnection a(String str) throws Exception {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
        httpsURLConnection.setConnectTimeout(Constants.CONNECTION_TIMEOUT_VERIFY);
        httpsURLConnection.setReadTimeout(Constants.CONNECTION_TIMEOUT_VERIFY);
        return httpsURLConnection;
    }

    private static HttpsURLConnection a(Connect.ProviderMode providerMode, String str) throws Exception {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getBaseUrl(providerMode));
        return a(B.q(sb2, a(), str));
    }

    private static void a(HttpsURLConnection httpsURLConnection) throws Exception {
        httpsURLConnection.setRequestMethod("GET");
    }

    private static void a(HttpsURLConnection httpsURLConnection, Map<String, String> map) throws Exception {
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setDoOutput(true);
        OutputStream outputStream = httpsURLConnection.getOutputStream();
        outputStream.write(StringUtils.getBytes(a(map)));
        outputStream.flush();
        outputStream.close();
    }

    private static String a() {
        return ":443";
    }

    private static void a(String str, HttpsURLConnection httpsURLConnection) throws Exception {
        if (str != null) {
            Logger.info("Response: [_" + httpsURLConnection.getResponseCode() + "] " + httpsURLConnection.getURL() + "\n");
        }
    }

    private static Boolean a(HttpsURLConnection httpsURLConnection, String str) {
        String headerField;
        boolean z5 = false;
        try {
            httpsURLConnection.setInstanceFollowRedirects(false);
            int responseCode = httpsURLConnection.getResponseCode();
            if ((responseCode == 302 || responseCode == 301 || responseCode == 303) && (headerField = httpsURLConnection.getHeaderField("Location")) != null && headerField.contains(str)) {
                z5 = true;
            }
            return Boolean.valueOf(z5);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }
}
