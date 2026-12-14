package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class o implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49390a;

    /* renamed from: b, reason: collision with root package name */
    public String f49391b;

    /* renamed from: c, reason: collision with root package name */
    public String f49392c;

    /* renamed from: d, reason: collision with root package name */
    public ConcurrentHashMap f49393d;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49390a != null) {
            objectWriter.q("name").u(this.f49390a);
        }
        if (this.f49391b != null) {
            objectWriter.q("version").u(this.f49391b);
        }
        if (this.f49392c != null) {
            objectWriter.q("raw_description").u(this.f49392c);
        }
        ConcurrentHashMap concurrentHashMap = this.f49393d;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49393d, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
