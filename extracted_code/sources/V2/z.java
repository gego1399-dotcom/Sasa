package V2;

/* loaded from: classes3.dex */
public final class z implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final long f16547a;

    /* renamed from: b, reason: collision with root package name */
    public final F2.l f16548b;

    public z(long j10, F2.l lVar) {
        this.f16547a = j10;
        this.f16548b = lVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f16547a, ((z) obj).f16547a);
    }
}
