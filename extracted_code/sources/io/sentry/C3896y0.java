package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3896y0 implements P {

    /* renamed from: a, reason: collision with root package name */
    public SentryId f49700a;

    /* renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap f49701b;

    public C3896y0(SentryId sentryId) {
        this.f49700a = sentryId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3896y0) {
            return this.f49700a.equals(((C3896y0) obj).f49700a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49700a});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("profiler_id").I(iLogger, this.f49700a);
        ConcurrentHashMap concurrentHashMap = this.f49701b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49701b.get(str));
            }
        }
        objectWriter.F();
    }
}
