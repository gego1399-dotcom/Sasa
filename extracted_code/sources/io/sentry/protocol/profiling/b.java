package io.sentry.protocol.profiling;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.AbstractMap;

/* loaded from: classes4.dex */
public final class b implements P {

    /* renamed from: a, reason: collision with root package name */
    public double f49399a;

    /* renamed from: b, reason: collision with root package name */
    public int f49400b;

    /* renamed from: c, reason: collision with root package name */
    public String f49401c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractMap f49402d;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("timestamp").I(iLogger, Vb.c.s(this.f49399a));
        objectWriter.q("stack_id").I(iLogger, Integer.valueOf(this.f49400b));
        if (this.f49401c != null) {
            objectWriter.q(CrashHianalyticsData.THREAD_ID).I(iLogger, this.f49401c);
        }
        AbstractMap abstractMap = this.f49402d;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49402d.get(str));
            }
        }
        objectWriter.F();
    }
}
