package Ak;

/* renamed from: Ak.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0112i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f924a;

    /* renamed from: b, reason: collision with root package name */
    public final int f925b;

    public C0112i(int i10, Object obj) {
        this.f924a = obj;
        this.f925b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0112i)) {
            return false;
        }
        C0112i c0112i = (C0112i) obj;
        return this.f924a == c0112i.f924a && this.f925b == c0112i.f925b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f924a) * 65535) + this.f925b;
    }
}
