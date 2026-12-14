package B;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.n0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0151n0 implements InterfaceC0148m {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0148m f1240a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1241b;

    public C0151n0(A a2, long j10) {
        this.f1240a = a2;
        this.f1241b = j10;
    }

    @Override // B.InterfaceC0148m
    public final R0 a(Q0 q02) {
        return new C0153o0(this.f1240a.a(q02), this.f1241b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0151n0)) {
            return false;
        }
        C0151n0 c0151n0 = (C0151n0) obj;
        return c0151n0.f1241b == this.f1241b && Intrinsics.areEqual(c0151n0.f1240a, this.f1240a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f1241b) + (this.f1240a.hashCode() * 31);
    }
}
