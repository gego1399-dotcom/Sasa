package k2;

/* renamed from: k2.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4006f {

    /* renamed from: a, reason: collision with root package name */
    public final long f50328a;

    /* renamed from: b, reason: collision with root package name */
    public final long f50329b;

    public C4006f(long j10, long j11) {
        if (j11 == 0) {
            this.f50328a = 0L;
            this.f50329b = 1L;
        } else {
            this.f50328a = j10;
            this.f50329b = j11;
        }
    }

    public final String toString() {
        return this.f50328a + "/" + this.f50329b;
    }
}
