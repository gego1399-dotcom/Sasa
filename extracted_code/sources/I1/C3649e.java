package i1;

import Ak.C0111h;

/* renamed from: i1.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3649e implements InterfaceC3651g {

    /* renamed from: a, reason: collision with root package name */
    public final int f46604a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46605b;

    public C3649e(int i10, int i11) {
        this.f46604a = i10;
        this.f46605b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        j1.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // i1.InterfaceC3651g
    public final void a(C2.r rVar) {
        int i10 = rVar.f2373c;
        C0111h c0111h = (C0111h) rVar.f2376f;
        int i11 = this.f46605b;
        int i12 = i10 + i11;
        if (((i10 ^ i12) & (i11 ^ i12)) < 0) {
            i12 = c0111h.l();
        }
        rVar.d(rVar.f2373c, Math.min(i12, c0111h.l()));
        int i13 = rVar.f2372b;
        int i14 = this.f46604a;
        int i15 = i13 - i14;
        if (((i13 ^ i15) & (i14 ^ i13)) < 0) {
            i15 = 0;
        }
        rVar.d(Math.max(0, i15), rVar.f2372b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3649e)) {
            return false;
        }
        C3649e c3649e = (C3649e) obj;
        return this.f46604a == c3649e.f46604a && this.f46605b == c3649e.f46605b;
    }

    public final int hashCode() {
        return (this.f46604a * 31) + this.f46605b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb2.append(this.f46604a);
        sb2.append(", lengthAfterCursor=");
        return j0.f.j(sb2, this.f46605b, ')');
    }
}
