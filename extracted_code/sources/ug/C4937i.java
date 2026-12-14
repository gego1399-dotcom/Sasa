package ug;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4937i {

    /* renamed from: a, reason: collision with root package name */
    public final String f55681a;

    /* renamed from: b, reason: collision with root package name */
    public final long f55682b;

    /* renamed from: c, reason: collision with root package name */
    public final long f55683c;

    /* renamed from: d, reason: collision with root package name */
    public final long f55684d;

    /* renamed from: e, reason: collision with root package name */
    public final long f55685e;

    public C4937i(long j10, long j11, long j12, long j13, String str) {
        this.f55681a = str;
        this.f55682b = j10;
        this.f55683c = j11;
        this.f55684d = j12;
        this.f55685e = j13;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55681a, Long.valueOf(this.f55682b), Long.valueOf(this.f55683c), Long.valueOf(this.f55684d), Long.valueOf(this.f55685e));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4937i.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4937i c4937i = (C4937i) obj;
        return r0.r.f(this.f55681a, c4937i.f55681a) && r0.r.f(Long.valueOf(this.f55682b), Long.valueOf(c4937i.f55682b)) && r0.r.f(Long.valueOf(this.f55683c), Long.valueOf(c4937i.f55683c)) && r0.r.f(Long.valueOf(this.f55684d), Long.valueOf(c4937i.f55684d)) && r0.r.f(Long.valueOf(this.f55685e), Long.valueOf(c4937i.f55685e));
    }

    public final int hashCode() {
        return r0.r.g(Long.valueOf(this.f55685e)) + ((r0.r.g(Long.valueOf(this.f55684d)) + ((r0.r.g(Long.valueOf(this.f55683c)) + ((r0.r.g(Long.valueOf(this.f55682b)) + ((r0.r.g(this.f55681a) + (C4937i.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BleConnectionParametersUpdated(deviceId=");
        sb2.append(this.f55681a);
        sb2.append(", interval=");
        sb2.append(this.f55682b);
        sb2.append(", latency=");
        sb2.append(this.f55683c);
        sb2.append(", supervisionTimeout=");
        sb2.append(this.f55684d);
        sb2.append(", status=");
        return Rh.C.r(sb2, this.f55685e, ')');
    }
}
