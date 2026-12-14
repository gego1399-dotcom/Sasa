package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class w implements P {

    /* renamed from: a, reason: collision with root package name */
    public String[] f49453a;

    /* renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap f49454b;

    public w(w wVar) {
        this.f49453a = wVar.f49453a;
        this.f49454b = io.sentry.util.a.m(wVar.f49454b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f49453a, ((w) obj).f49453a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f49453a);
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49453a != null) {
            objectWriter.q("active_profiles").I(iLogger, this.f49453a);
        }
        ConcurrentHashMap concurrentHashMap = this.f49454b;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49454b, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
