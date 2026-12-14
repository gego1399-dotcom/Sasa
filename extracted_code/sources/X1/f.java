package x1;

/* loaded from: classes3.dex */
public final class f implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public h f57346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f57347b;

    public f(g gVar) {
        this.f57347b = gVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f57346a.f57353b - ((h) obj).f57353b;
    }

    public final String toString() {
        String str = "[ ";
        if (this.f57346a != null) {
            for (int i10 = 0; i10 < 9; i10++) {
                StringBuilder m = j0.f.m(str);
                m.append(this.f57346a.f57359h[i10]);
                m.append(" ");
                str = m.toString();
            }
        }
        StringBuilder o3 = j0.f.o(str, "] ");
        o3.append(this.f57346a);
        return o3.toString();
    }
}
