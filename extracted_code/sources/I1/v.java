package i1;

import Ak.C0111h;
import androidx.room.I;

/* loaded from: classes3.dex */
public final class v implements InterfaceC3651g {

    /* renamed from: a, reason: collision with root package name */
    public final int f46635a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46636b;

    public v(int i10, int i11) {
        this.f46635a = i10;
        this.f46636b = i11;
    }

    @Override // i1.InterfaceC3651g
    public final void a(C2.r rVar) {
        int U10 = I.U(this.f46635a, 0, ((C0111h) rVar.f2376f).l());
        int U11 = I.U(this.f46636b, 0, ((C0111h) rVar.f2376f).l());
        if (U10 < U11) {
            rVar.j(U10, U11);
        } else {
            rVar.j(U11, U10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f46635a == vVar.f46635a && this.f46636b == vVar.f46636b;
    }

    public final int hashCode() {
        return (this.f46635a * 31) + this.f46636b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetSelectionCommand(start=");
        sb2.append(this.f46635a);
        sb2.append(", end=");
        return j0.f.j(sb2, this.f46636b, ')');
    }
}
