package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class c implements P {

    /* renamed from: a, reason: collision with root package name */
    public Long f49298a;

    /* renamed from: b, reason: collision with root package name */
    public Double f49299b;

    /* renamed from: c, reason: collision with root package name */
    public Long f49300c;

    /* renamed from: d, reason: collision with root package name */
    public Double f49301d;

    /* renamed from: e, reason: collision with root package name */
    public Long f49302e;

    /* renamed from: f, reason: collision with root package name */
    public Double f49303f;

    /* renamed from: g, reason: collision with root package name */
    public Long f49304g;

    /* renamed from: h, reason: collision with root package name */
    public Long f49305h;

    /* renamed from: i, reason: collision with root package name */
    public Long f49306i;

    /* renamed from: j, reason: collision with root package name */
    public Long f49307j;

    /* renamed from: k, reason: collision with root package name */
    public Long f49308k;

    /* renamed from: l, reason: collision with root package name */
    public ConcurrentHashMap f49309l;

    public c(c cVar) {
        this.f49298a = cVar.f49298a;
        this.f49299b = cVar.f49299b;
        this.f49300c = cVar.f49300c;
        this.f49301d = cVar.f49301d;
        this.f49302e = cVar.f49302e;
        this.f49303f = cVar.f49303f;
        this.f49304g = cVar.f49304g;
        this.f49305h = cVar.f49305h;
        this.f49306i = cVar.f49306i;
        this.f49307j = cVar.f49307j;
        this.f49308k = cVar.f49308k;
        this.f49309l = io.sentry.util.a.m(cVar.f49309l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (io.sentry.util.a.g(this.f49298a, cVar.f49298a) && io.sentry.util.a.g(this.f49299b, cVar.f49299b) && io.sentry.util.a.g(this.f49300c, cVar.f49300c) && io.sentry.util.a.g(this.f49301d, cVar.f49301d) && io.sentry.util.a.g(this.f49302e, cVar.f49302e) && io.sentry.util.a.g(this.f49303f, cVar.f49303f) && io.sentry.util.a.g(this.f49304g, cVar.f49304g) && io.sentry.util.a.g(this.f49305h, cVar.f49305h) && io.sentry.util.a.g(this.f49306i, cVar.f49306i) && io.sentry.util.a.g(this.f49307j, cVar.f49307j) && io.sentry.util.a.g(this.f49308k, cVar.f49308k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49298a, this.f49299b, this.f49300c, this.f49301d, this.f49302e, this.f49303f, this.f49304g, this.f49305h, this.f49306i, this.f49307j, this.f49308k});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49298a != null) {
            objectWriter.q("gc.total_count").C(this.f49298a);
        }
        if (this.f49299b != null) {
            objectWriter.q("gc.total_time").C(this.f49299b);
        }
        if (this.f49300c != null) {
            objectWriter.q("gc.blocking_count").C(this.f49300c);
        }
        if (this.f49301d != null) {
            objectWriter.q("gc.blocking_time").C(this.f49301d);
        }
        if (this.f49302e != null) {
            objectWriter.q("gc.pre_oome_count").C(this.f49302e);
        }
        if (this.f49303f != null) {
            objectWriter.q("gc.waiting_time").C(this.f49303f);
        }
        if (this.f49304g != null) {
            objectWriter.q("memory.free").C(this.f49304g);
        }
        if (this.f49305h != null) {
            objectWriter.q("memory.free_until_gc").C(this.f49305h);
        }
        if (this.f49306i != null) {
            objectWriter.q("memory.free_until_oome").C(this.f49306i);
        }
        if (this.f49307j != null) {
            objectWriter.q("memory.total").C(this.f49307j);
        }
        if (this.f49308k != null) {
            objectWriter.q("memory.max").C(this.f49308k);
        }
        ConcurrentHashMap concurrentHashMap = this.f49309l;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49309l, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
