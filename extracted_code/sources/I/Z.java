package I;

import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class Z implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f6780a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6781b;

    public Z(p0 p0Var, int i10) {
        this.f6780a = p0Var;
        this.f6781b = i10;
    }

    @Override // I.p0
    public final int a(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        if (((tVar == q1.t.f54259a ? 8 : 2) & this.f6781b) != 0) {
            return this.f6780a.a(interfaceC4633e, tVar);
        }
        return 0;
    }

    @Override // I.p0
    public final int b(InterfaceC4633e interfaceC4633e, q1.t tVar) {
        if (((tVar == q1.t.f54259a ? 4 : 1) & this.f6781b) != 0) {
            return this.f6780a.b(interfaceC4633e, tVar);
        }
        return 0;
    }

    @Override // I.p0
    public final int c(InterfaceC4633e interfaceC4633e) {
        if ((this.f6781b & 32) != 0) {
            return this.f6780a.c(interfaceC4633e);
        }
        return 0;
    }

    @Override // I.p0
    public final int d(InterfaceC4633e interfaceC4633e) {
        if ((this.f6781b & 16) != 0) {
            return this.f6780a.d(interfaceC4633e);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z5 = (Z) obj;
        return Intrinsics.areEqual(this.f6780a, z5.f6780a) && this.f6781b == z5.f6781b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6781b) + (this.f6780a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f6780a);
        sb2.append(" only ");
        StringBuilder sb3 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb4 = new StringBuilder();
        int i10 = AbstractC0461d.f6801d;
        int i11 = this.f6781b;
        if ((i11 & i10) == i10) {
            AbstractC0461d.j(sb4, "Start");
        }
        int i12 = AbstractC0461d.f6803f;
        if ((i11 & i12) == i12) {
            AbstractC0461d.j(sb4, "Left");
        }
        if ((i11 & 16) == 16) {
            AbstractC0461d.j(sb4, "Top");
        }
        int i13 = AbstractC0461d.f6802e;
        if ((i11 & i13) == i13) {
            AbstractC0461d.j(sb4, "End");
        }
        int i14 = AbstractC0461d.f6804g;
        if ((i11 & i14) == i14) {
            AbstractC0461d.j(sb4, "Right");
        }
        if ((i11 & 32) == 32) {
            AbstractC0461d.j(sb4, "Bottom");
        }
        String sb5 = sb4.toString();
        Intrinsics.c(sb5, "toString(...)");
        sb3.append(sb5);
        sb3.append(')');
        sb2.append((Object) sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}
