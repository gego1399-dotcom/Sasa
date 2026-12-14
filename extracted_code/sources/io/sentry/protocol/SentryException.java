package io.sentry.protocol;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class SentryException implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49271a;

    /* renamed from: b, reason: collision with root package name */
    public String f49272b;

    /* renamed from: c, reason: collision with root package name */
    public String f49273c;

    /* renamed from: d, reason: collision with root package name */
    public Long f49274d;

    /* renamed from: e, reason: collision with root package name */
    public t f49275e;

    /* renamed from: f, reason: collision with root package name */
    public k f49276f;

    /* renamed from: g, reason: collision with root package name */
    public HashMap f49277g;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49271a != null) {
            objectWriter.q("type").u(this.f49271a);
        }
        if (this.f49272b != null) {
            objectWriter.q(AppMeasurementSdk.ConditionalUserProperty.VALUE).u(this.f49272b);
        }
        if (this.f49273c != null) {
            objectWriter.q("module").u(this.f49273c);
        }
        if (this.f49274d != null) {
            objectWriter.q(CrashHianalyticsData.THREAD_ID).C(this.f49274d);
        }
        if (this.f49275e != null) {
            objectWriter.q("stacktrace").I(iLogger, this.f49275e);
        }
        if (this.f49276f != null) {
            objectWriter.q("mechanism").I(iLogger, this.f49276f);
        }
        HashMap hashMap = this.f49277g;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49277g.get(str));
            }
        }
        objectWriter.F();
    }
}
