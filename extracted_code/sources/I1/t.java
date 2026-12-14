package i1;

import Ak.C0111h;
import androidx.room.I;

/* loaded from: classes3.dex */
public final class t implements InterfaceC3651g {

    /* renamed from: a, reason: collision with root package name */
    public final int f46631a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46632b;

    public t(int i10, int i11) {
        this.f46631a = i10;
        this.f46632b = i11;
    }

    @Override // i1.InterfaceC3651g
    public final void a(C2.r rVar) {
        boolean z5 = rVar.f2374d != -1;
        C0111h c0111h = (C0111h) rVar.f2376f;
        if (z5) {
            rVar.f2374d = -1;
            rVar.f2375e = -1;
        }
        int U10 = I.U(this.f46631a, 0, c0111h.l());
        int U11 = I.U(this.f46632b, 0, c0111h.l());
        if (U10 != U11) {
            if (U10 < U11) {
                rVar.i(U10, U11);
            } else {
                rVar.i(U11, U10);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f46631a == tVar.f46631a && this.f46632b == tVar.f46632b;
    }

    public final int hashCode() {
        return (this.f46631a * 31) + this.f46632b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingRegionCommand(start=");
        sb2.append(this.f46631a);
        sb2.append(", end=");
        return j0.f.j(sb2, this.f46632b, ')');
    }
}
