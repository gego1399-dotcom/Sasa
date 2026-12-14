package io.sentry.protocol;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class l implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49372a;

    /* renamed from: b, reason: collision with root package name */
    public String f49373b;

    /* renamed from: c, reason: collision with root package name */
    public String f49374c;

    /* renamed from: d, reason: collision with root package name */
    public String f49375d;

    /* renamed from: e, reason: collision with root package name */
    public String f49376e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f49377f;

    /* renamed from: g, reason: collision with root package name */
    public ConcurrentHashMap f49378g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (io.sentry.util.a.g(this.f49372a, lVar.f49372a) && io.sentry.util.a.g(this.f49373b, lVar.f49373b) && io.sentry.util.a.g(this.f49374c, lVar.f49374c) && io.sentry.util.a.g(this.f49375d, lVar.f49375d) && io.sentry.util.a.g(this.f49376e, lVar.f49376e) && io.sentry.util.a.g(this.f49377f, lVar.f49377f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49372a, this.f49373b, this.f49374c, this.f49375d, this.f49376e, this.f49377f});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        if (this.f49372a != null) {
            objectWriter.q("name").u(this.f49372a);
        }
        if (this.f49373b != null) {
            objectWriter.q("version").u(this.f49373b);
        }
        if (this.f49374c != null) {
            objectWriter.q("raw_description").u(this.f49374c);
        }
        if (this.f49375d != null) {
            objectWriter.q("build").u(this.f49375d);
        }
        if (this.f49376e != null) {
            objectWriter.q("kernel_version").u(this.f49376e);
        }
        if (this.f49377f != null) {
            objectWriter.q("rooted").L(this.f49377f);
        }
        ConcurrentHashMap concurrentHashMap = this.f49378g;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49378g, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
