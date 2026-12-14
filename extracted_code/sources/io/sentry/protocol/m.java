package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class m implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49379a;

    /* renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap f49380b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f49381c;

    /* renamed from: d, reason: collision with root package name */
    public Long f49382d;

    /* renamed from: e, reason: collision with root package name */
    public Object f49383e;

    /* renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f49384f;

    public m(m mVar) {
        this.f49379a = mVar.f49379a;
        this.f49380b = io.sentry.util.a.m(mVar.f49380b);
        this.f49384f = io.sentry.util.a.m(mVar.f49384f);
        this.f49381c = mVar.f49381c;
        this.f49382d = mVar.f49382d;
        this.f49383e = mVar.f49383e;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49379a != null) {
            objectWriter.q("cookies").u(this.f49379a);
        }
        if (this.f49380b != null) {
            objectWriter.q("headers").I(iLogger, this.f49380b);
        }
        if (this.f49381c != null) {
            objectWriter.q("status_code").I(iLogger, this.f49381c);
        }
        if (this.f49382d != null) {
            objectWriter.q("body_size").I(iLogger, this.f49382d);
        }
        if (this.f49383e != null) {
            objectWriter.q("data").I(iLogger, this.f49383e);
        }
        ConcurrentHashMap concurrentHashMap = this.f49384f;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49384f, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
