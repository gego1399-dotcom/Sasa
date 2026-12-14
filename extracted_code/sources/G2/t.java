package G2;

import java.util.TreeSet;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final long f5531a;

    /* renamed from: b, reason: collision with root package name */
    public final TreeSet f5532b = new TreeSet(new s());

    /* renamed from: c, reason: collision with root package name */
    public long f5533c;

    public t(long j10) {
        this.f5531a = j10;
    }

    public final void a(b bVar, long j10) {
        while (this.f5533c + j10 > this.f5531a && !this.f5532b.isEmpty()) {
            j jVar = (j) this.f5532b.first();
            w wVar = (w) bVar;
            synchronized (wVar) {
                wVar.n(jVar);
            }
        }
    }

    public final void b(w wVar, x xVar) {
        this.f5532b.add(xVar);
        this.f5533c += xVar.f5502c;
        a(wVar, 0L);
    }
}
