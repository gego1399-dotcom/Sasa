package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class x implements P {

    /* renamed from: a, reason: collision with root package name */
    public final String f49455a;

    /* renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap f49456b;

    public x(String str) {
        this.f49455a = str;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        String str = this.f49455a;
        if (str != null) {
            objectWriter.q("source").I(iLogger, str);
        }
        ConcurrentHashMap concurrentHashMap = this.f49456b;
        if (concurrentHashMap != null) {
            for (String str2 : concurrentHashMap.keySet()) {
                C.z(this.f49456b, str2, objectWriter, str2, iLogger);
            }
        }
        objectWriter.F();
    }
}
