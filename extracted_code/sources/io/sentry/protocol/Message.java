package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Message implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49255a;

    /* renamed from: b, reason: collision with root package name */
    public String f49256b;

    /* renamed from: c, reason: collision with root package name */
    public List f49257c;

    /* renamed from: d, reason: collision with root package name */
    public ConcurrentHashMap f49258d;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49255a != null) {
            objectWriter.q("formatted").u(this.f49255a);
        }
        if (this.f49256b != null) {
            objectWriter.q("message").u(this.f49256b);
        }
        List list = this.f49257c;
        if (list != null && !list.isEmpty()) {
            objectWriter.q("params").I(iLogger, this.f49257c);
        }
        ConcurrentHashMap concurrentHashMap = this.f49258d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49258d, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
