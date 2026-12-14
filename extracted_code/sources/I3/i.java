package I3;

/* loaded from: classes3.dex */
public final class i extends H3.j implements Comparable {

    /* renamed from: j, reason: collision with root package name */
    public long f7463j;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        if (b(4) != iVar.b(4)) {
            return b(4) ? 1 : -1;
        }
        long j10 = this.f6106f - iVar.f6106f;
        if (j10 == 0) {
            j10 = this.f7463j - iVar.f7463j;
            if (j10 == 0) {
                return 0;
            }
        }
        return j10 > 0 ? 1 : -1;
    }
}
