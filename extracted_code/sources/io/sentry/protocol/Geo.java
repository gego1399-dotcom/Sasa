package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Geo implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49251a;

    /* renamed from: b, reason: collision with root package name */
    public String f49252b;

    /* renamed from: c, reason: collision with root package name */
    public String f49253c;

    /* renamed from: d, reason: collision with root package name */
    public ConcurrentHashMap f49254d;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49251a != null) {
            objectWriter.q("city").u(this.f49251a);
        }
        if (this.f49252b != null) {
            objectWriter.q("country_code").u(this.f49252b);
        }
        if (this.f49253c != null) {
            objectWriter.q("region").u(this.f49253c);
        }
        ConcurrentHashMap concurrentHashMap = this.f49254d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49254d, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
