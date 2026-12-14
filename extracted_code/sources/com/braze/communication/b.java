package com.braze.communication;

import android.net.TrafficStats;
import com.adjust.sdk.Constants;
import com.braze.support.BrazeLogger;
import com.braze.support.p;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final int f24310b = (int) TimeUnit.SECONDS.toMillis(15);

    /* renamed from: a, reason: collision with root package name */
    public final int f24311a;

    public b(int i10) {
        this.f24311a = i10;
    }

    public final d a(com.braze.requests.util.d requestTarget, HashMap requestHeaders, JSONObject payload) {
        Intrinsics.d(requestTarget, "requestTarget");
        Intrinsics.d(requestHeaders, "requestHeaders");
        Intrinsics.d(payload, "payload");
        TrafficStats.setThreadStatsTag(1337);
        URL url = requestTarget.f25106c;
        Map map = t.f50853a;
        int i10 = -1;
        try {
            HttpURLConnection a2 = a(url, payload, requestHeaders);
            i10 = a2.getResponseCode();
            Map<String, List<String>> headerFields = a2.getHeaderFields();
            Intrinsics.c(headerFields, "getHeaderFields(...)");
            map = p.a(headerFields);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.a(a2), kotlin.text.a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            try {
                String O6 = Vb.c.O(bufferedReader);
                bufferedReader.close();
                return new d(i10, map, new JSONObject(O6));
            } finally {
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new D5.a(requestTarget, 0), 4, (Object) null);
            return new d(i10, map, 4);
        }
    }

    public static final String a(com.braze.requests.util.d dVar) {
        return "Failed request to [" + dVar + "]";
    }

    public final HttpURLConnection a(URL url, JSONObject payload, HashMap headers) {
        Intrinsics.d(url, "url");
        Intrinsics.d(payload, "payload");
        Intrinsics.d(headers, "headers");
        String jSONObject = payload.toString();
        Intrinsics.c(jSONObject, "toString(...)");
        Charset forName = Charset.forName(Constants.ENCODING);
        Intrinsics.c(forName, "forName(...)");
        byte[] bytes = jSONObject.getBytes(forName);
        Intrinsics.c(bytes, "getBytes(...)");
        HttpURLConnection a2 = g.f24355a.a(url);
        for (Map.Entry entry : headers.entrySet()) {
            a2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        a2.setConnectTimeout(f24310b);
        a2.setReadTimeout(this.f24311a);
        a2.setUseCaches(false);
        a2.setInstanceFollowRedirects(false);
        a2.setRequestMethod("POST");
        a2.setDoOutput(true);
        a2.setFixedLengthStreamingMode(bytes.length);
        OutputStream outputStream = a2.getOutputStream();
        try {
            outputStream.write(bytes);
            Unit unit = Unit.INSTANCE;
            outputStream.close();
            return a2;
        } finally {
        }
    }
}
