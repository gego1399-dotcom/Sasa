package io.sentry;

import com.adjust.sdk.Constants;
import com.huawei.hms.framework.common.ContainerUtils;
import io.sentry.util.AutoClosableReentrantLock;
import j$.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes4.dex */
public final class BaggageHeader {

    /* renamed from: a, reason: collision with root package name */
    public final String f47750a;

    public BaggageHeader(String str) {
        this.f47750a = str;
    }

    public static BaggageHeader a(C3842b c3842b) {
        String str;
        String str2;
        C3842b c3842b2 = c3842b;
        String str3 = "%20";
        BaggageHeader baggageHeader = null;
        String str4 = C3842b.a(c3842b2.f48996h, null, true).f48993e;
        ConcurrentHashMap concurrentHashMap = c3842b2.f48989a;
        ILogger iLogger = c3842b2.f48996h;
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        if (str4 == null || str4.isEmpty()) {
            str = "";
        } else {
            sb2.append(str4);
            Charset charset = io.sentry.util.p.f49623a;
            int i11 = 0;
            while (i10 < str4.length()) {
                if (str4.charAt(i10) == ',') {
                    i11++;
                }
                i10++;
            }
            i10 = i11 + 1;
            str = ",";
        }
        AutoClosableReentrantLock autoClosableReentrantLock = c3842b2.f48990b;
        autoClosableReentrantLock.a();
        try {
            TreeSet treeSet = new TreeSet(Collections.list(concurrentHashMap.keys()));
            autoClosableReentrantLock.close();
            treeSet.add("sentry-sample_rate");
            treeSet.add("sentry-sample_rand");
            Iterator it = treeSet.iterator();
            int i12 = i10;
            String str5 = str;
            while (it.hasNext()) {
                String str6 = (String) it.next();
                BaggageHeader baggageHeader2 = baggageHeader;
                String c2 = "sentry-sample_rate".equals(str6) ? C3842b.c(c3842b2.f48991c) : "sentry-sample_rand".equals(str6) ? C3842b.c(c3842b2.f48992d) : (String) concurrentHashMap.get(str6);
                if (c2 != null) {
                    if (i12 >= 64) {
                        iLogger.n(SentryLevel.ERROR, "Not adding baggage value %s as the total number of list members would exceed the maximum of %s.", str6, 64);
                    } else {
                        try {
                            str2 = str3;
                        } catch (Throwable th2) {
                            th = th2;
                            str2 = str3;
                        }
                        try {
                            String str7 = str5 + URLEncoder.encode(str6, Constants.ENCODING).replaceAll("\\+", str3) + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(c2, Constants.ENCODING).replaceAll("\\+", str3);
                            if (sb2.length() + str7.length() > 8192) {
                                iLogger.n(SentryLevel.ERROR, "Not adding baggage value %s as the total header value length would exceed the maximum of %s.", str6, Integer.valueOf(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE));
                            } else {
                                i12++;
                                sb2.append(str7);
                                str5 = ",";
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            iLogger.h(SentryLevel.ERROR, th, "Unable to encode baggage key value pair (key=%s,value=%s).", str6, c2);
                            c3842b2 = c3842b;
                            baggageHeader = baggageHeader2;
                            str3 = str2;
                        }
                        c3842b2 = c3842b;
                        baggageHeader = baggageHeader2;
                        str3 = str2;
                    }
                }
                str2 = str3;
                c3842b2 = c3842b;
                baggageHeader = baggageHeader2;
                str3 = str2;
            }
            BaggageHeader baggageHeader3 = baggageHeader;
            String sb3 = sb2.toString();
            return sb3.isEmpty() ? baggageHeader3 : new BaggageHeader(sb3);
        } finally {
        }
    }

    public final String b() {
        return this.f47750a;
    }
}
