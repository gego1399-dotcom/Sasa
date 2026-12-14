package a0;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: a0.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1093v {

    /* renamed from: a, reason: collision with root package name */
    public final C1092u f19589a;

    /* renamed from: b, reason: collision with root package name */
    public final C1092u f19590b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f19591c;

    public C1093v(C1092u c1092u, C1092u c1092u2, boolean z5) {
        this.f19589a = c1092u;
        this.f19590b = c1092u2;
        this.f19591c = z5;
    }

    public static C1093v a(C1093v c1093v, C1092u c1092u, C1092u c1092u2, boolean z5, int i10) {
        if ((i10 & 1) != 0) {
            c1092u = c1093v.f19589a;
        }
        if ((i10 & 2) != 0) {
            c1092u2 = c1093v.f19590b;
        }
        c1093v.getClass();
        return new C1093v(c1092u, c1092u2, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1093v)) {
            return false;
        }
        C1093v c1093v = (C1093v) obj;
        return Intrinsics.areEqual(this.f19589a, c1093v.f19589a) && Intrinsics.areEqual(this.f19590b, c1093v.f19590b) && this.f19591c == c1093v.f19591c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f19591c) + ((this.f19590b.hashCode() + (this.f19589a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Selection(start=");
        sb2.append(this.f19589a);
        sb2.append(", end=");
        sb2.append(this.f19590b);
        sb2.append(", handlesCrossed=");
        return AbstractC0032a.h(sb2, this.f19591c, ')');
    }
}
