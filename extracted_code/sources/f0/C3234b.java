package f0;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;
import t0.C4828i;

/* renamed from: f0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3234b implements x {

    /* renamed from: a, reason: collision with root package name */
    public final C4828i f44329a;

    /* renamed from: b, reason: collision with root package name */
    public final C4828i f44330b;

    /* renamed from: c, reason: collision with root package name */
    public final int f44331c;

    public C3234b(C4828i c4828i, C4828i c4828i2, int i10) {
        this.f44329a = c4828i;
        this.f44330b = c4828i2;
        this.f44331c = i10;
    }

    @Override // f0.x
    public final int a(q1.p pVar, long j10, int i10) {
        int a2 = this.f44330b.a(0, pVar.b());
        return pVar.f54255b + a2 + (-this.f44329a.a(0, i10)) + this.f44331c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3234b)) {
            return false;
        }
        C3234b c3234b = (C3234b) obj;
        return Intrinsics.areEqual(this.f44329a, c3234b.f44329a) && Intrinsics.areEqual(this.f44330b, c3234b.f44330b) && this.f44331c == c3234b.f44331c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f44331c) + AbstractC0032a.c(this.f44330b.f54988a, Float.hashCode(this.f44329a.f54988a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(menuAlignment=");
        sb2.append(this.f44329a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f44330b);
        sb2.append(", offset=");
        return j0.f.j(sb2, this.f44331c, ')');
    }
}
