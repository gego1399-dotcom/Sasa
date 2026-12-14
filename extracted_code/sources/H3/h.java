package H3;

/* loaded from: classes3.dex */
public final class h implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f6136a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f6137b;

    public h(long j10, byte[] bArr) {
        this.f6136a = j10;
        this.f6137b = bArr;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f6136a, ((h) obj).f6136a);
    }
}
