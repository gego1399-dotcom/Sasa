package L;

/* renamed from: L.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0558a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f9444a;

    /* renamed from: b, reason: collision with root package name */
    public long f9445b;

    public long a() {
        if (this.f9444a) {
            return Long.MAX_VALUE;
        }
        return Math.max(0L, this.f9445b - System.nanoTime());
    }
}
