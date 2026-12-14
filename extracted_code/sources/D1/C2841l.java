package d1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: d1.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2841l extends AbstractC2842m {

    /* renamed from: a, reason: collision with root package name */
    public final String f41687a;

    /* renamed from: b, reason: collision with root package name */
    public final K f41688b;

    public C2841l(String str, K k10) {
        this.f41687a = str;
        this.f41688b = k10;
    }

    @Override // d1.AbstractC2842m
    public final K a() {
        return this.f41688b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2841l)) {
            return false;
        }
        C2841l c2841l = (C2841l) obj;
        return Intrinsics.areEqual(this.f41687a, c2841l.f41687a) && Intrinsics.areEqual(this.f41688b, c2841l.f41688b) && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        int hashCode = this.f41687a.hashCode() * 31;
        K k10 = this.f41688b;
        return (hashCode + (k10 != null ? k10.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("LinkAnnotation.Url(url="), this.f41687a, ')');
    }
}
