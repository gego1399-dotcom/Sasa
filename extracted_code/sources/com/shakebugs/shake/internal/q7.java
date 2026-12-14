package com.shakebugs.shake.internal;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q7 {

    /* renamed from: c, reason: collision with root package name */
    public static final a f41010c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f41011a;

    /* renamed from: b, reason: collision with root package name */
    private final String[] f41012b = {URLCredentialContract.FeedEntry.COLUMN_NAME_PASSWORD, "secret", "passwd", "api_key", "apikey", "access_token", "auth_token", "credentials", "mysql_pwd", "stripetoken", "Authorization", "Proxy-Authorization", "card[number]", "token"};

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public q7() {
        HashMap hashMap = new HashMap();
        this.f41011a = hashMap;
        Pattern emailPattern = Pattern.compile("[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]{2,}");
        Pattern ipv4Pattern = Pattern.compile("\\d{1,3}[.]\\d{1,3}[.]\\d{1,3}[.]\\d{1,3}");
        Pattern mastercardPattern = Pattern.compile("(?:5[1-5][0-9]{2}|222[1-9]|22[3-9][0-9]|2[3-6][0-9]{2}|27[01][0-9]|2720)[0-9]{12}");
        Pattern visaPattern = Pattern.compile("\\b([4]\\d{3}[\\s]\\d{4}[\\s]\\d{4}[\\s]\\d{4}|[4]\\d{3}[-]\\d{4}[-]\\d{4}[-\n]\\d{4}|[4]\\d{3}[.]\\d{4}[.]\\d{4}[.]\\d{4}|[4]\\d{3}\\d{4}\\d{4}\\d{4})\\b");
        Pattern americanPattern = Pattern.compile("3[47][0-9]{13}");
        Pattern creditCardPattern = Pattern.compile("\\b(3[47]\\d{2}([ -]?)(?!(\\d)\\3{5}|123456|234567|345678)\\d{6}\\2(?!(\\d)\\4{4})\\d{5}|((4\\d|5[1-5]|65)\\d{2}|6011)([ -]?)(?!(\\d)\\8{3}|1234|3456|5678)\\d{4}\\7(?!(\\d)\\9{3})\\d{4}\\7\\d{4})\\b");
        Pattern bearerTokenPattern = Pattern.compile("Bearer\\s[A-Za-z0-9-.]*");
        Intrinsics.c(emailPattern, "emailPattern");
        hashMap.put("Email address regex", emailPattern);
        Intrinsics.c(ipv4Pattern, "ipv4Pattern");
        hashMap.put("IPv4 Address regex", ipv4Pattern);
        Intrinsics.c(mastercardPattern, "mastercardPattern");
        hashMap.put("Mastercard number regex", mastercardPattern);
        Intrinsics.c(visaPattern, "visaPattern");
        hashMap.put("Visa numbers regex", visaPattern);
        Intrinsics.c(americanPattern, "americanPattern");
        hashMap.put("American express number regex", americanPattern);
        Intrinsics.c(creditCardPattern, "creditCardPattern");
        hashMap.put("Credit card number regex", creditCardPattern);
        Intrinsics.c(bearerTokenPattern, "bearerTokenPattern");
        hashMap.put("Bearer token regex", bearerTokenPattern);
    }

    public final void a(NetworkRequest networkRequest) {
        Intrinsics.d(networkRequest, "networkRequest");
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap treeMap = new TreeMap(comparator);
        Map<String, String> requestHeaders = networkRequest.getRequestHeaders();
        Intrinsics.c(requestHeaders, "networkRequest.requestHeaders");
        treeMap.putAll(requestHeaders);
        TreeMap treeMap2 = new TreeMap(comparator);
        Map<String, String> responseHeaders = networkRequest.getResponseHeaders();
        Intrinsics.c(responseHeaders, "networkRequest.responseHeaders");
        treeMap2.putAll(responseHeaders);
        for (String str : this.f41012b) {
            if (treeMap.containsKey(str)) {
                treeMap.remove(str);
                treeMap.put(str, "data_redacted");
            }
            if (treeMap2.containsKey(str)) {
                treeMap2.remove(str);
                treeMap2.put(str, "data_redacted");
            }
        }
        Iterator it = this.f41011a.entrySet().iterator();
        while (it.hasNext()) {
            Pattern pattern = (Pattern) ((Map.Entry) it.next()).getValue();
            for (Map.Entry entry : treeMap.entrySet()) {
                String str2 = (String) entry.getValue();
                entry.setValue(str2 != null ? pattern.matcher(str2).replaceAll("data_redacted") : null);
            }
            for (Map.Entry entry2 : treeMap2.entrySet()) {
                String str3 = (String) entry2.getValue();
                entry2.setValue(str3 != null ? pattern.matcher(str3).replaceAll("data_redacted") : null);
            }
        }
        networkRequest.setRequestHeaders(treeMap);
        networkRequest.setResponseHeaders(treeMap2);
        String responseBody = networkRequest.getResponseBody();
        String requestBody = networkRequest.getRequestBody();
        for (String str4 : this.f41012b) {
            Pattern compile = Pattern.compile("(\"" + kotlin.text.p.k1(kotlin.text.p.k1(str4, "[", "\\["), "]", "\\]") + "\":\\s*\")[^\"]*(\")");
            responseBody = responseBody != null ? compile.matcher(responseBody).replaceAll("$1data_redacted$2") : null;
            requestBody = requestBody != null ? compile.matcher(requestBody).replaceAll("$1data_redacted$2") : null;
        }
        Iterator it2 = this.f41011a.entrySet().iterator();
        while (it2.hasNext()) {
            Pattern pattern2 = (Pattern) ((Map.Entry) it2.next()).getValue();
            responseBody = responseBody != null ? pattern2.matcher(responseBody).replaceAll("data_redacted") : null;
            requestBody = requestBody != null ? pattern2.matcher(requestBody).replaceAll("data_redacted") : null;
        }
        networkRequest.setRequestBody(requestBody);
        networkRequest.setResponseBody(responseBody);
    }

    public final void a(NotificationEvent notificationEvent) {
        Intrinsics.d(notificationEvent, "notificationEvent");
        String title = notificationEvent.getTitle();
        Iterator it = this.f41011a.entrySet().iterator();
        while (it.hasNext()) {
            title = title != null ? ((Pattern) ((Map.Entry) it.next()).getValue()).matcher(title).replaceAll("data_redacted") : null;
        }
        notificationEvent.setTitle(title);
        String description = notificationEvent.getDescription();
        Iterator it2 = this.f41011a.entrySet().iterator();
        while (it2.hasNext()) {
            description = description != null ? ((Pattern) ((Map.Entry) it2.next()).getValue()).matcher(description).replaceAll("data_redacted") : null;
        }
        notificationEvent.setDescription(description);
    }

    public final void a(TouchEvent touchEvent) {
        Intrinsics.d(touchEvent, "touchEvent");
        String property = touchEvent.getProperty();
        Iterator it = this.f41011a.entrySet().iterator();
        while (it.hasNext()) {
            property = property != null ? ((Pattern) ((Map.Entry) it.next()).getValue()).matcher(property).replaceAll("data_redacted") : null;
        }
        touchEvent.setProperty(property);
    }
}
