package f3;

/* renamed from: f3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3260a {

    /* renamed from: a, reason: collision with root package name */
    public final long f44416a;

    /* renamed from: b, reason: collision with root package name */
    public final long f44417b;

    public C3260a(long j10, long j11) {
        this.f44416a = j10;
        this.f44417b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3260a)) {
            return false;
        }
        C3260a c3260a = (C3260a) obj;
        return this.f44416a == c3260a.f44416a && this.f44417b == c3260a.f44417b;
    }

    public final int hashCode() {
        return (((int) this.f44416a) * 31) + ((int) this.f44417b);
    }
}
