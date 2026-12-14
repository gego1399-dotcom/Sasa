package B;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class E implements InterfaceC0148m {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0169x f976a;

    /* renamed from: b, reason: collision with root package name */
    public final long f977b;

    public E(InterfaceC0169x interfaceC0169x, long j10) {
        Y y6 = Y.f1088a;
        this.f976a = interfaceC0169x;
        this.f977b = j10;
    }

    @Override // B.InterfaceC0148m
    public final R0 a(Q0 q02) {
        T0 a2 = this.f976a.a(q02);
        Y y6 = Y.f1088a;
        return new W0(a2, this.f977b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        if (!Intrinsics.areEqual(e10.f976a, this.f976a)) {
            return false;
        }
        Y y6 = Y.f1088a;
        return e10.f977b == this.f977b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f977b) + ((Y.f1088a.hashCode() + (this.f976a.hashCode() * 31)) * 31);
    }
}
