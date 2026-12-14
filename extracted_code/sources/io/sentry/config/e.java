package io.sentry.config;

import A.B;
import io.sentry.util.p;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes4.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f49065a;

    /* renamed from: b, reason: collision with root package name */
    public final Properties f49066b;

    public e(String str, Properties properties) {
        this.f49065a = str;
        io.sentry.util.a.p(properties, "properties are required");
        this.f49066b = properties;
    }

    @Override // io.sentry.config.d
    public final Map getMap() {
        String q5 = B.q(new StringBuilder(), this.f49065a, "tags.");
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f49066b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str = (String) entry.getKey();
                if (str.startsWith(q5)) {
                    hashMap.put(str.substring(q5.length()), p.c((String) entry.getValue()));
                }
            }
        }
        return hashMap;
    }

    @Override // io.sentry.config.d
    public final String getProperty(String str) {
        return p.c(this.f49066b.getProperty(this.f49065a + str));
    }

    public e(Properties properties) {
        this("", properties);
    }
}
