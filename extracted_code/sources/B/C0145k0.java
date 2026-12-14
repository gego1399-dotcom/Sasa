package B;

/* renamed from: B.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0145k0 implements InterfaceC0169x {

    /* renamed from: a, reason: collision with root package name */
    public final int f1218a;

    public C0145k0(int i10) {
        this.f1218a = i10;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0145k0) && ((C0145k0) obj).f1218a == this.f1218a;
    }

    public final int hashCode() {
        return this.f1218a;
    }

    @Override // B.InterfaceC0148m
    public final T0 a(Q0 q02) {
        return new Z0(this.f1218a, false);
    }
}
