package com.shakebugs.shake.internal.domain.models;

import A.B;
import Ne.a;
import Ne.c;
import com.google.gson.i;
import com.google.gson.j;
import com.huawei.hms.flutter.map.constants.Param;
import com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent;
import j0.f;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class NetworkRequest extends ActivityHistoryEvent {

    @a
    @c(Param.DURATION)
    private float duration;

    @a
    @c("method")
    private String method;

    @a
    @c("request_body")
    private String requestBody;

    @a
    @c("request_headers")
    private Map<String, String> requestHeaders;

    @a
    @c("response_body")
    private String responseBody;

    @a
    @c("response_headers")
    private Map<String, String> responseHeaders;

    @a
    @c("status_code")
    private String statusCode;

    @a
    @c("url")
    private String url;

    public NetworkRequest(String str, String str2, String str3, String str4, Map<String, String> map, String str5, Map<String, String> map2, float f6, String str6) {
        this.method = str;
        this.statusCode = str2;
        this.url = str3;
        this.requestBody = str4;
        this.requestHeaders = map;
        this.responseBody = str5;
        this.responseHeaders = map2;
        this.duration = f6;
        this.timestamp = str6;
        this.eventType = ActivityHistoryEvent.EventType.NETWORK_REQUEST;
    }

    @Override // com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent
    public String format() {
        i a2 = new j().a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.timestamp);
        sb2.append(": ");
        sb2.append(this.method);
        sb2.append(" ");
        StringBuilder o3 = f.o(B.q(f.o(B.q(sb2, this.url, "\n"), "Status: "), this.statusCode, "\n"), "Duration: ");
        o3.append(this.duration);
        o3.append(" ms\n");
        StringBuilder o10 = f.o(o3.toString(), "Request headers: ");
        o10.append(a2.h(this.requestHeaders));
        o10.append("\n");
        StringBuilder o11 = f.o(B.q(f.o(o10.toString(), "Request body: "), this.requestBody, "\n"), "Response headers: ");
        o11.append(a2.h(this.responseHeaders));
        o11.append("\n");
        StringBuilder o12 = f.o(o11.toString(), "Response body: ");
        o12.append(this.responseBody);
        return o12.toString();
    }

    public float getDuration() {
        return this.duration;
    }

    public String getMethod() {
        return this.method;
    }

    public String getRequestBody() {
        String str = this.requestBody;
        if (str == null) {
            str = "";
        }
        this.requestBody = str;
        return str;
    }

    public Map<String, String> getRequestHeaders() {
        Map<String, String> map = this.requestHeaders;
        return map == null ? new HashMap() : map;
    }

    public String getResponseBody() {
        String str = this.responseBody;
        if (str == null) {
            str = "";
        }
        this.responseBody = str;
        return str;
    }

    public Map<String, String> getResponseHeaders() {
        Map<String, String> map = this.responseHeaders;
        return map == null ? new HashMap() : map;
    }

    public String getStatusCode() {
        return this.statusCode;
    }

    public String getUrl() {
        return this.url;
    }

    public void setDuration(float f6) {
        this.duration = f6;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setRequestBody(String str) {
        this.requestBody = str;
    }

    public void setRequestHeaders(Map<String, String> map) {
        this.requestHeaders = map;
    }

    public void setResponseBody(String str) {
        this.responseBody = str;
    }

    public void setResponseHeaders(Map<String, String> map) {
        this.responseHeaders = map;
    }

    public void setStatusCode(String str) {
        this.statusCode = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public NetworkRequest() {
        this.eventType = ActivityHistoryEvent.EventType.NETWORK_REQUEST;
    }
}
