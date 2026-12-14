package I;

import h0.H0;
import h0.InterfaceC3475b0;
import q1.InterfaceC4633e;

/* renamed from: I.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0458a implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6782a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6783b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f6784c = androidx.compose.runtime.d.j(I1.b.f6916e);

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f6785d = androidx.compose.runtime.d.j(Boolean.TRUE);

    public C0458a(int i10, String str) {
        this.f6782a = i10;
        this.f6783b = str;
    }

    @Override // I.p0
    public final int a(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        return e().f6917a;
    }

    @Override // I.p0
    public final int b(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        return e().f6919c;
    }

    @Override // I.p0
    public final int c(InterfaceC4633e interfaceC4633e) {
        return e().f6920d;
    }

    @Override // I.p0
    public final int d(InterfaceC4633e interfaceC4633e) {
        return e().f6918b;
    }

    public final I1.b e() {
        return (I1.b) ((H0) this.f6784c).getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0458a) {
            return this.f6782a == ((C0458a) obj).f6782a;
        }
        return false;
    }

    public final void f(R1.H0 h02, int i10) {
        int i11 = this.f6782a;
        if (i10 == 0 || (i10 & i11) != 0) {
            ((H0) this.f6784c).setValue(h02.f13098a.i(i11));
            ((H0) this.f6785d).setValue(Boolean.valueOf(h02.f13098a.u(i11)));
        }
    }

    public final int hashCode() {
        return this.f6782a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6783b);
        sb2.append('(');
        sb2.append(e().f6917a);
        sb2.append(", ");
        sb2.append(e().f6918b);
        sb2.append(", ");
        sb2.append(e().f6919c);
        sb2.append(", ");
        return j0.f.j(sb2, e().f6920d, ')');
    }
}
