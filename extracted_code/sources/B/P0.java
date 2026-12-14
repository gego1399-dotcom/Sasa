package B;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class P0 implements InterfaceC0169x {

    /* renamed from: a, reason: collision with root package name */
    public final int f1062a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1063b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0171y f1064c;

    public P0(int i10, InterfaceC0171y interfaceC0171y, int i11) {
        this((i11 & 1) != 0 ? 300 : i10, 0, (i11 & 4) != 0 ? AbstractC0173z.f1319a : interfaceC0171y);
    }

    @Override // B.InterfaceC0148m
    public final R0 a(Q0 q02) {
        return new a1(this.f1062a, this.f1063b, this.f1064c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof P0) {
            P0 p02 = (P0) obj;
            if (p02.f1062a == this.f1062a && p02.f1063b == this.f1063b && Intrinsics.areEqual(p02.f1064c, this.f1064c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f1064c.hashCode() + (this.f1062a * 31)) * 31) + this.f1063b;
    }

    @Override // B.InterfaceC0169x, B.InterfaceC0148m
    public final T0 a(Q0 q02) {
        return new a1(this.f1062a, this.f1063b, this.f1064c);
    }

    public P0(int i10, int i11, InterfaceC0171y interfaceC0171y) {
        this.f1062a = i10;
        this.f1063b = i11;
        this.f1064c = interfaceC0171y;
    }
}
