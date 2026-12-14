package io.sentry;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3856f1 implements P {

    /* renamed from: a, reason: collision with root package name */
    public int f49091a;

    /* renamed from: b, reason: collision with root package name */
    public String f49092b;

    /* renamed from: c, reason: collision with root package name */
    public String f49093c;

    /* renamed from: d, reason: collision with root package name */
    public String f49094d;

    /* renamed from: e, reason: collision with root package name */
    public Long f49095e;

    /* renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f49096f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3856f1.class != obj.getClass()) {
            return false;
        }
        return io.sentry.util.a.g(this.f49092b, ((C3856f1) obj).f49092b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49092b});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("type").e(this.f49091a);
        if (this.f49092b != null) {
            objectWriter.q("address").u(this.f49092b);
        }
        if (this.f49093c != null) {
            objectWriter.q("package_name").u(this.f49093c);
        }
        if (this.f49094d != null) {
            objectWriter.q("class_name").u(this.f49094d);
        }
        if (this.f49095e != null) {
            objectWriter.q(CrashHianalyticsData.THREAD_ID).C(this.f49095e);
        }
        ConcurrentHashMap concurrentHashMap = this.f49096f;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                Rh.C.z(this.f49096f, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
