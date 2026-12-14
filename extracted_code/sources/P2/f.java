package P2;

import d3.AbstractC2851b;
import java.util.List;

/* loaded from: classes3.dex */
public final class f extends AbstractC2851b {

    /* renamed from: d, reason: collision with root package name */
    public final List f12043d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12044e;

    public f(long j10, List list) {
        super(0L, list.size() - 1);
        this.f12044e = j10;
        this.f12043d = list;
    }

    @Override // d3.n
    public final long c() {
        a();
        return this.f12044e + ((R2.j) this.f12043d.get((int) this.f41744c)).f13308e;
    }

    @Override // d3.n
    public final long d() {
        a();
        R2.j jVar = (R2.j) this.f12043d.get((int) this.f41744c);
        return this.f12044e + jVar.f13308e + jVar.f13306c;
    }
}
