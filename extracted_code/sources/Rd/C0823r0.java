package Rd;

/* renamed from: Rd.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0823r0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0825s0 f14267a;

    /* renamed from: b, reason: collision with root package name */
    public final C0829u0 f14268b;

    /* renamed from: c, reason: collision with root package name */
    public final C0827t0 f14269c;

    public C0823r0(C0825s0 c0825s0, C0829u0 c0829u0, C0827t0 c0827t0) {
        this.f14267a = c0825s0;
        this.f14268b = c0829u0;
        this.f14269c = c0827t0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0823r0) {
            C0823r0 c0823r0 = (C0823r0) obj;
            if (this.f14267a.equals(c0823r0.f14267a) && this.f14268b.equals(c0823r0.f14268b) && this.f14269c.equals(c0823r0.f14269c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f14267a.hashCode() ^ 1000003) * 1000003) ^ this.f14268b.hashCode()) * 1000003) ^ this.f14269c.hashCode();
    }

    public final String toString() {
        return "StaticSessionData{appData=" + this.f14267a + ", osData=" + this.f14268b + ", deviceData=" + this.f14269c + "}";
    }
}
