package Q3;

/* loaded from: classes3.dex */
public final class f implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final int f12742a;

    /* renamed from: b, reason: collision with root package name */
    public final b f12743b;

    public f(int i10, b bVar) {
        this.f12742a = i10;
        this.f12743b = bVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f12742a, ((f) obj).f12742a);
    }
}
