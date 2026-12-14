package ug;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f55832a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f55833b;

    public y0(long j10, byte[] data) {
        Intrinsics.d(data, "data");
        this.f55832a = j10;
        this.f55833b = data;
    }

    public final long a() {
        return this.f55832a;
    }

    public final byte[] b() {
        return this.f55833b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List c() {
        return CollectionsKt.listOf(Long.valueOf(this.f55832a), this.f55833b);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), y0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        y0 y0Var = (y0) obj;
        return r0.r.f(Long.valueOf(this.f55832a), Long.valueOf(y0Var.f55832a)) && r0.r.f(this.f55833b, y0Var.f55833b);
    }

    public final int hashCode() {
        return r0.r.g(this.f55833b) + ((r0.r.g(Long.valueOf(this.f55832a)) + (y0.class.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "UniversalManufacturerData(companyIdentifier=" + this.f55832a + ", data=" + Arrays.toString(this.f55833b) + ')';
    }
}
