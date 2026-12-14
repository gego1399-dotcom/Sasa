package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class d implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49310a;

    /* renamed from: b, reason: collision with root package name */
    public String f49311b;

    /* renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap f49312c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (io.sentry.util.a.g(this.f49310a, dVar.f49310a) && io.sentry.util.a.g(this.f49311b, dVar.f49311b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49310a, this.f49311b});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49310a != null) {
            objectWriter.q("name").u(this.f49310a);
        }
        if (this.f49311b != null) {
            objectWriter.q("version").u(this.f49311b);
        }
        ConcurrentHashMap concurrentHashMap = this.f49312c;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49312c, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
