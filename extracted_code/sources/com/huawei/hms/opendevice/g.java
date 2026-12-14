package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.huawei.hms.support.log.HMSLog;
import j$.net.URLEncoder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class g {

    public enum a {
        GET("GET"),
        POST("POST");


        /* renamed from: a, reason: collision with root package name */
        private String f34790a;

        a(String str) {
            this.f34790a = str;
        }

        public String a() {
            return this.f34790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.io.BufferedOutputStream, java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v6 */
    public static String a(Context context, String str, String str2, Map<String, String> map) {
        Throwable th2;
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        HttpURLConnection httpURLConnection2;
        BufferedInputStream bufferedInputStream2;
        InputStream inputStream;
        ?? r10;
        InputStream inputStream2;
        Closeable closeable;
        HttpURLConnection httpURLConnection3;
        Throwable th3;
        Closeable closeable2 = null;
        if (str2 == 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        int i10 = -1;
        try {
            try {
                httpURLConnection2 = a((Context) context, (String) str, (Map<String, String>) map, a.POST.a());
                if (httpURLConnection2 == null) {
                    p.a(httpURLConnection2);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                }
                try {
                    r10 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                    try {
                        r10.write(str2.getBytes(Constants.ENCODING));
                        r10.flush();
                        i10 = httpURLConnection2.getResponseCode();
                        HMSLog.d("PushHttpClient", "http post response code: " + i10);
                        inputStream = i10 >= 400 ? httpURLConnection2.getErrorStream() : httpURLConnection2.getInputStream();
                    } catch (IOException unused) {
                        inputStream = null;
                    } catch (RuntimeException unused2) {
                        inputStream = null;
                    } catch (Exception unused3) {
                        inputStream = null;
                    } catch (Throwable th4) {
                        th3 = th4;
                        inputStream = null;
                    }
                    try {
                        bufferedInputStream2 = new BufferedInputStream(inputStream);
                        try {
                            String a2 = p.a((InputStream) bufferedInputStream2);
                            Zl.b.n(r10);
                            Zl.b.n(inputStream);
                            Zl.b.n(bufferedInputStream2);
                            p.a(httpURLConnection2);
                            HMSLog.i("PushHttpClient", "close connection");
                            return a2;
                        } catch (IOException unused4) {
                            HMSLog.w("PushHttpClient", "http execute encounter IOException - http code:" + i10);
                            context = httpURLConnection2;
                            str = r10;
                            str2 = inputStream;
                            map = bufferedInputStream2;
                            Zl.b.n(str);
                            Zl.b.n(str2);
                            Zl.b.n(map);
                            p.a((HttpURLConnection) context);
                            HMSLog.i("PushHttpClient", "close connection");
                            return null;
                        } catch (RuntimeException unused5) {
                            HMSLog.w("PushHttpClient", "http execute encounter RuntimeException - http code:" + i10);
                            context = httpURLConnection2;
                            str = r10;
                            str2 = inputStream;
                            map = bufferedInputStream2;
                            Zl.b.n(str);
                            Zl.b.n(str2);
                            Zl.b.n(map);
                            p.a((HttpURLConnection) context);
                            HMSLog.i("PushHttpClient", "close connection");
                            return null;
                        } catch (Exception unused6) {
                            HMSLog.w("PushHttpClient", "http execute encounter unknown exception - http code:" + i10);
                            context = httpURLConnection2;
                            str = r10;
                            str2 = inputStream;
                            map = bufferedInputStream2;
                            Zl.b.n(str);
                            Zl.b.n(str2);
                            Zl.b.n(map);
                            p.a((HttpURLConnection) context);
                            HMSLog.i("PushHttpClient", "close connection");
                            return null;
                        } catch (Throwable th5) {
                            th2 = th5;
                            closeable2 = bufferedInputStream2;
                            httpURLConnection3 = httpURLConnection2;
                            closeable = r10;
                            inputStream2 = inputStream;
                            Zl.b.n(closeable);
                            Zl.b.n(inputStream2);
                            Zl.b.n(closeable2);
                            p.a(httpURLConnection3);
                            HMSLog.i("PushHttpClient", "close connection");
                            throw th2;
                        }
                    } catch (IOException unused7) {
                        bufferedInputStream2 = null;
                        HMSLog.w("PushHttpClient", "http execute encounter IOException - http code:" + i10);
                        context = httpURLConnection2;
                        str = r10;
                        str2 = inputStream;
                        map = bufferedInputStream2;
                        Zl.b.n(str);
                        Zl.b.n(str2);
                        Zl.b.n(map);
                        p.a((HttpURLConnection) context);
                        HMSLog.i("PushHttpClient", "close connection");
                        return null;
                    } catch (RuntimeException unused8) {
                        bufferedInputStream2 = null;
                        HMSLog.w("PushHttpClient", "http execute encounter RuntimeException - http code:" + i10);
                        context = httpURLConnection2;
                        str = r10;
                        str2 = inputStream;
                        map = bufferedInputStream2;
                        Zl.b.n(str);
                        Zl.b.n(str2);
                        Zl.b.n(map);
                        p.a((HttpURLConnection) context);
                        HMSLog.i("PushHttpClient", "close connection");
                        return null;
                    } catch (Exception unused9) {
                        bufferedInputStream2 = null;
                        HMSLog.w("PushHttpClient", "http execute encounter unknown exception - http code:" + i10);
                        context = httpURLConnection2;
                        str = r10;
                        str2 = inputStream;
                        map = bufferedInputStream2;
                        Zl.b.n(str);
                        Zl.b.n(str2);
                        Zl.b.n(map);
                        p.a((HttpURLConnection) context);
                        HMSLog.i("PushHttpClient", "close connection");
                        return null;
                    } catch (Throwable th6) {
                        th3 = th6;
                        th2 = th3;
                        httpURLConnection3 = httpURLConnection2;
                        closeable = r10;
                        inputStream2 = inputStream;
                        Zl.b.n(closeable);
                        Zl.b.n(inputStream2);
                        Zl.b.n(closeable2);
                        p.a(httpURLConnection3);
                        HMSLog.i("PushHttpClient", "close connection");
                        throw th2;
                    }
                } catch (IOException unused10) {
                    r10 = 0;
                    inputStream = null;
                    bufferedInputStream2 = null;
                    HMSLog.w("PushHttpClient", "http execute encounter IOException - http code:" + i10);
                    context = httpURLConnection2;
                    str = r10;
                    str2 = inputStream;
                    map = bufferedInputStream2;
                    Zl.b.n(str);
                    Zl.b.n(str2);
                    Zl.b.n(map);
                    p.a((HttpURLConnection) context);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (RuntimeException unused11) {
                    r10 = 0;
                    inputStream = null;
                    bufferedInputStream2 = null;
                    HMSLog.w("PushHttpClient", "http execute encounter RuntimeException - http code:" + i10);
                    context = httpURLConnection2;
                    str = r10;
                    str2 = inputStream;
                    map = bufferedInputStream2;
                    Zl.b.n(str);
                    Zl.b.n(str2);
                    Zl.b.n(map);
                    p.a((HttpURLConnection) context);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (Exception unused12) {
                    r10 = 0;
                    inputStream = null;
                    bufferedInputStream2 = null;
                    HMSLog.w("PushHttpClient", "http execute encounter unknown exception - http code:" + i10);
                    context = httpURLConnection2;
                    str = r10;
                    str2 = inputStream;
                    map = bufferedInputStream2;
                    Zl.b.n(str);
                    Zl.b.n(str2);
                    Zl.b.n(map);
                    p.a((HttpURLConnection) context);
                    HMSLog.i("PushHttpClient", "close connection");
                    return null;
                } catch (Throwable th7) {
                    th2 = th7;
                    bufferedInputStream = null;
                    httpURLConnection = httpURLConnection2;
                    bufferedInputStream2 = bufferedInputStream;
                    httpURLConnection2 = httpURLConnection;
                    inputStream = bufferedInputStream;
                    r10 = closeable2;
                    closeable2 = bufferedInputStream2;
                    httpURLConnection3 = httpURLConnection2;
                    closeable = r10;
                    inputStream2 = inputStream;
                    Zl.b.n(closeable);
                    Zl.b.n(inputStream2);
                    Zl.b.n(closeable2);
                    p.a(httpURLConnection3);
                    HMSLog.i("PushHttpClient", "close connection");
                    throw th2;
                }
            } catch (Throwable th8) {
                th2 = th8;
                closeable2 = str;
                httpURLConnection2 = context;
                inputStream = str2;
                bufferedInputStream2 = map;
                r10 = closeable2;
                closeable2 = bufferedInputStream2;
                httpURLConnection3 = httpURLConnection2;
                closeable = r10;
                inputStream2 = inputStream;
                Zl.b.n(closeable);
                Zl.b.n(inputStream2);
                Zl.b.n(closeable2);
                p.a(httpURLConnection3);
                HMSLog.i("PushHttpClient", "close connection");
                throw th2;
            }
        } catch (IOException unused13) {
            httpURLConnection2 = null;
        } catch (RuntimeException unused14) {
            httpURLConnection2 = null;
        } catch (Exception unused15) {
            httpURLConnection2 = null;
        } catch (Throwable th9) {
            th2 = th9;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
    }

    private static HttpURLConnection a(Context context, String str, Map<String, String> map, String str2) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        a(context, httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty("Connection", "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), Constants.ENCODING));
                }
            }
        }
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(android.content.Context r2, java.net.HttpURLConnection r3) throws java.lang.Exception {
        /*
            java.lang.String r0 = "PushHttpClient"
            boolean r1 = r3 instanceof javax.net.ssl.HttpsURLConnection
            if (r1 == 0) goto L44
            javax.net.ssl.HttpsURLConnection r3 = (javax.net.ssl.HttpsURLConnection) r3
            Ff.a r2 = Ff.a.a(r2)     // Catch: java.lang.IllegalArgumentException -> Ld java.lang.IllegalAccessException -> L13 java.io.IOException -> L19 java.security.GeneralSecurityException -> L1f java.security.KeyStoreException -> L25 java.security.NoSuchAlgorithmException -> L2b
            goto L31
        Ld:
            java.lang.String r2 = "Get SocketFactory Illegal Argument Exception."
            com.huawei.hms.support.log.HMSLog.w(r0, r2)
            goto L30
        L13:
            java.lang.String r2 = "Get SocketFactory Illegal Access Exception."
            com.huawei.hms.support.log.HMSLog.w(r0, r2)
            goto L30
        L19:
            java.lang.String r2 = "Get SocketFactory IO Exception."
            com.huawei.hms.support.log.HMSLog.w(r0, r2)
            goto L30
        L1f:
            java.lang.String r2 = "Get SocketFactory General Security Exception."
            com.huawei.hms.support.log.HMSLog.w(r0, r2)
            goto L30
        L25:
            java.lang.String r2 = "Get SocketFactory Key Store exception."
            com.huawei.hms.support.log.HMSLog.w(r0, r2)
            goto L30
        L2b:
            java.lang.String r2 = "Get SocketFactory Algorithm Exception."
            com.huawei.hms.support.log.HMSLog.w(r0, r2)
        L30:
            r2 = 0
        L31:
            if (r2 == 0) goto L3c
            r3.setSSLSocketFactory(r2)
            org.apache.http.conn.ssl.StrictHostnameVerifier r2 = Ff.a.f5154d
            r3.setHostnameVerifier(r2)
            return
        L3c:
            java.lang.Exception r2 = new java.lang.Exception
            java.lang.String r3 = "No ssl socket factory set."
            r2.<init>(r3)
            throw r2
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.opendevice.g.a(android.content.Context, java.net.HttpURLConnection):void");
    }
}
