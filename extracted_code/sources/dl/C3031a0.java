package dl;

/* renamed from: dl.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3031a0 implements InterfaceC3053l0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f42975a;

    public C3031a0(boolean z5) {
        this.f42975a = z5;
    }

    @Override // dl.InterfaceC3053l0
    public final z0 b() {
        return null;
    }

    @Override // dl.InterfaceC3053l0
    public final boolean i() {
        return this.f42975a;
    }

    public final String toString() {
        return Rh.C.s(new StringBuilder("Empty{"), this.f42975a ? "Active" : "New", '}');
    }
}
