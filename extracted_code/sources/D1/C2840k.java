package d1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: d1.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2840k extends AbstractC2842m {

    /* renamed from: a, reason: collision with root package name */
    public final String f41685a;

    /* renamed from: b, reason: collision with root package name */
    public final K f41686b;

    public C2840k(String str, K k10) {
        this.f41685a = str;
        this.f41686b = k10;
    }

    @Override // d1.AbstractC2842m
    public final K a() {
        return this.f41686b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2840k)) {
            return false;
        }
        C2840k c2840k = (C2840k) obj;
        return Intrinsics.areEqual(this.f41685a, c2840k.f41685a) && Intrinsics.areEqual(this.f41686b, c2840k.f41686b) && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        int hashCode = this.f41685a.hashCode() * 31;
        K k10 = this.f41686b;
        return (hashCode + (k10 != null ? k10.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f41685a, ')');
    }
}
