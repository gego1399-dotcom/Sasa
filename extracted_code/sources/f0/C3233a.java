package f0;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;
import t0.C4827h;

/* renamed from: f0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3233a implements w {

    /* renamed from: a, reason: collision with root package name */
    public final C4827h f44326a;

    /* renamed from: b, reason: collision with root package name */
    public final C4827h f44327b;

    /* renamed from: c, reason: collision with root package name */
    public final int f44328c;

    public C3233a(C4827h c4827h, C4827h c4827h2, int i10) {
        this.f44326a = c4827h;
        this.f44327b = c4827h2;
        this.f44328c = i10;
    }

    @Override // f0.w
    public final int a(q1.p pVar, long j10, int i10, q1.t tVar) {
        int a2 = this.f44327b.a(0, pVar.d(), tVar);
        int i11 = -this.f44326a.a(0, i10, tVar);
        q1.t tVar2 = q1.t.f54259a;
        int i12 = this.f44328c;
        if (tVar != tVar2) {
            i12 = -i12;
        }
        return pVar.f54254a + a2 + i11 + i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3233a)) {
            return false;
        }
        C3233a c3233a = (C3233a) obj;
        return Intrinsics.areEqual(this.f44326a, c3233a.f44326a) && Intrinsics.areEqual(this.f44327b, c3233a.f44327b) && this.f44328c == c3233a.f44328c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f44328c) + AbstractC0032a.c(this.f44327b.f54987a, Float.hashCode(this.f44326a.f54987a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Horizontal(menuAlignment=");
        sb2.append(this.f44326a);
        sb2.append(", anchorAlignment=");
        sb2.append(this.f44327b);
        sb2.append(", offset=");
        return j0.f.j(sb2, this.f44328c, ')');
    }
}
