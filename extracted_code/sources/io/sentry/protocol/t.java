package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.AbstractMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class t implements P {

    /* renamed from: a, reason: collision with root package name */
    public List f49437a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractMap f49438b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f49439c;

    /* renamed from: d, reason: collision with root package name */
    public s f49440d;

    /* renamed from: e, reason: collision with root package name */
    public ConcurrentHashMap f49441e;

    public t(List list) {
        this.f49437a = list;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49437a != null) {
            objectWriter.q("frames").I(iLogger, this.f49437a);
        }
        if (this.f49438b != null) {
            objectWriter.q("registers").I(iLogger, this.f49438b);
        }
        if (this.f49439c != null) {
            objectWriter.q("snapshot").L(this.f49439c);
        }
        if (this.f49440d != null) {
            objectWriter.q("instruction_addr_adjustment").I(iLogger, this.f49440d);
        }
        ConcurrentHashMap concurrentHashMap = this.f49441e;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49441e, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
