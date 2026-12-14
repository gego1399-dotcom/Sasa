package i1;

import Ak.C0111h;

/* renamed from: i1.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3650f implements InterfaceC3651g {

    /* renamed from: a, reason: collision with root package name */
    public final int f46606a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46607b;

    public C3650f(int i10, int i11) {
        this.f46606a = i10;
        this.f46607b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        j1.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // i1.InterfaceC3651g
    public final void a(C2.r rVar) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 < this.f46606a) {
                int i13 = i12 + 1;
                int i14 = rVar.f2372b;
                if (i14 <= i13) {
                    i12 = i14;
                    break;
                } else {
                    i12 = (Character.isHighSurrogate(rVar.e((i14 - i13) + (-1))) && Character.isLowSurrogate(rVar.e(rVar.f2372b - i13))) ? i12 + 2 : i13;
                    i11++;
                }
            } else {
                break;
            }
        }
        int i15 = 0;
        while (true) {
            if (i10 >= this.f46607b) {
                break;
            }
            int i16 = i15 + 1;
            int i17 = rVar.f2373c;
            C0111h c0111h = (C0111h) rVar.f2376f;
            if (i17 + i16 >= c0111h.l()) {
                i15 = c0111h.l() - rVar.f2373c;
                break;
            } else {
                i15 = (Character.isHighSurrogate(rVar.e((rVar.f2373c + i16) + (-1))) && Character.isLowSurrogate(rVar.e(rVar.f2373c + i16))) ? i15 + 2 : i16;
                i10++;
            }
        }
        int i18 = rVar.f2373c;
        rVar.d(i18, i15 + i18);
        int i19 = rVar.f2372b;
        rVar.d(i19 - i12, i19);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3650f)) {
            return false;
        }
        C3650f c3650f = (C3650f) obj;
        return this.f46606a == c3650f.f46606a && this.f46607b == c3650f.f46607b;
    }

    public final int hashCode() {
        return (this.f46606a * 31) + this.f46607b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb2.append(this.f46606a);
        sb2.append(", lengthAfterCursor=");
        return j0.f.j(sb2, this.f46607b, ')');
    }
}
