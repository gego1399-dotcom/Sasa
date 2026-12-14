package gd;

/* loaded from: classes3.dex */
public final class o extends g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f45295a;

    public o(Object obj) {
        this.f45295a = obj;
    }

    @Override // gd.g
    public final Object a() {
        return this.f45295a;
    }

    @Override // gd.g
    public final boolean b() {
        return true;
    }

    @Override // gd.g
    public final Object c() {
        return this.f45295a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f45295a.equals(((o) obj).f45295a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f45295a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f45295a + ")";
    }
}
