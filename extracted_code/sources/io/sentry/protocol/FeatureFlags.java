package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class FeatureFlags implements P {

    /* renamed from: a, reason: collision with root package name */
    public final List f49242a;

    /* renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap f49243b;

    public FeatureFlags(List list) {
        this.f49242a = list;
    }

    public final List a() {
        return this.f49242a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || FeatureFlags.class != obj.getClass()) {
            return false;
        }
        return io.sentry.util.a.g(this.f49242a, ((FeatureFlags) obj).f49242a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49242a});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("values").I(iLogger, this.f49242a);
        ConcurrentHashMap concurrentHashMap = this.f49243b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49243b.get(str));
            }
        }
        objectWriter.F();
    }
}
