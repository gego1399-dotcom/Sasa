package io.sentry.profilemeasurements;

import Rh.C;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class a implements P {

    /* renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f49218a;

    /* renamed from: b, reason: collision with root package name */
    public String f49219b;

    /* renamed from: c, reason: collision with root package name */
    public Collection f49220c;

    public a(String str, AbstractCollection abstractCollection) {
        this.f49219b = str;
        this.f49220c = abstractCollection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return io.sentry.util.a.g(this.f49218a, aVar.f49218a) && this.f49219b.equals(aVar.f49219b) && new ArrayList(this.f49220c).equals(new ArrayList(aVar.f49220c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49218a, this.f49219b, this.f49220c});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("unit").I(iLogger, this.f49219b);
        objectWriter.q("values").I(iLogger, this.f49220c);
        ConcurrentHashMap concurrentHashMap = this.f49218a;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49218a, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
