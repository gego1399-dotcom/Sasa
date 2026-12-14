package d1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: d1.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2834e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f41667a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41668b;

    /* renamed from: c, reason: collision with root package name */
    public final int f41669c;

    /* renamed from: d, reason: collision with root package name */
    public final String f41670d;

    public C2834e(Object obj, int i10, int i11, String str) {
        this.f41667a = obj;
        this.f41668b = i10;
        this.f41669c = i11;
        this.f41670d = str;
        if (i10 <= i11) {
            return;
        }
        j1.a.a("Reversed range is not supported");
    }

    public static C2834e a(C2834e c2834e, s sVar, int i10, int i11) {
        Object obj = sVar;
        if ((i11 & 1) != 0) {
            obj = c2834e.f41667a;
        }
        int i12 = c2834e.f41668b;
        if ((i11 & 4) != 0) {
            i10 = c2834e.f41669c;
        }
        return new C2834e(obj, i12, i10, c2834e.f41670d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2834e)) {
            return false;
        }
        C2834e c2834e = (C2834e) obj;
        return Intrinsics.areEqual(this.f41667a, c2834e.f41667a) && this.f41668b == c2834e.f41668b && this.f41669c == c2834e.f41669c && Intrinsics.areEqual(this.f41670d, c2834e.f41670d);
    }

    public final int hashCode() {
        Object obj = this.f41667a;
        return this.f41670d.hashCode() + A.B.e(this.f41669c, A.B.e(this.f41668b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Range(item=");
        sb2.append(this.f41667a);
        sb2.append(", start=");
        sb2.append(this.f41668b);
        sb2.append(", end=");
        sb2.append(this.f41669c);
        sb2.append(", tag=");
        return Rh.C.s(sb2, this.f41670d, ')');
    }

    public C2834e(int i10, int i11, Object obj) {
        this(obj, i10, i11, "");
    }
}
