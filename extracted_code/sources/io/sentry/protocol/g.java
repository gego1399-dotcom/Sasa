package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class g implements P {

    /* renamed from: a, reason: collision with root package name */
    public final String f49345a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f49346b;

    /* renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap f49347c;

    public g(String str, boolean z5) {
        this.f49345a = str;
        this.f49346b = z5;
    }

    public final String a() {
        return this.f49345a;
    }

    public final Boolean b() {
        return Boolean.valueOf(this.f49346b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (io.sentry.util.a.g(this.f49345a, gVar.f49345a) && io.sentry.util.a.g(Boolean.valueOf(this.f49346b), Boolean.valueOf(gVar.f49346b))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49345a, Boolean.valueOf(this.f49346b)});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("flag").u(this.f49345a);
        objectWriter.q("result").i(this.f49346b);
        ConcurrentHashMap concurrentHashMap = this.f49347c;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49347c.get(str));
            }
        }
        objectWriter.F();
    }
}
