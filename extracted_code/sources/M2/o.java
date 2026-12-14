package M2;

import java.util.List;

/* loaded from: classes3.dex */
public final class o extends n {

    /* renamed from: j, reason: collision with root package name */
    public final List f10121j;

    public o(j jVar, long j10, long j11, long j12, long j13, List list, long j14, List list2, long j15, long j16) {
        super(jVar, j10, j11, j12, j13, list, j14, j15, j16);
        this.f10121j = list2;
    }

    @Override // M2.n
    public final long d(long j10) {
        return this.f10121j.size();
    }

    @Override // M2.n
    public final j h(k kVar, long j10) {
        return (j) this.f10121j.get((int) (j10 - this.f10115d));
    }

    @Override // M2.n
    public final boolean i() {
        return true;
    }
}
