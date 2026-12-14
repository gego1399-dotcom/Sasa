package H3;

import e3.C3175b;
import java.util.List;

/* loaded from: classes3.dex */
public final class d extends H2.g implements e {

    /* renamed from: d, reason: collision with root package name */
    public e f6132d;

    /* renamed from: e, reason: collision with root package name */
    public long f6133e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6134f = 1;

    /* renamed from: g, reason: collision with root package name */
    public Object f6135g;

    public /* synthetic */ d() {
    }

    @Override // H3.e
    public final int c(long j10) {
        e eVar = this.f6132d;
        eVar.getClass();
        return eVar.c(j10 - this.f6133e);
    }

    @Override // H3.e
    public final List f(long j10) {
        e eVar = this.f6132d;
        eVar.getClass();
        return eVar.f(j10 - this.f6133e);
    }

    @Override // H3.e
    public final long i(int i10) {
        e eVar = this.f6132d;
        eVar.getClass();
        return eVar.i(i10) + this.f6133e;
    }

    @Override // H2.g
    public final void k() {
        this.f5727a = 0;
        this.f6109b = 0L;
        this.f6110c = false;
        this.f6132d = null;
    }

    @Override // H2.g
    public final void l() {
        switch (this.f6134f) {
            case 0:
                ((C3175b) this.f6135g).n(this);
                break;
            default:
                I3.j jVar = (I3.j) ((Ch.d) this.f6135g).f2728b;
                jVar.getClass();
                k();
                jVar.f7465b.add(this);
                break;
        }
    }

    @Override // H3.e
    public final int n() {
        e eVar = this.f6132d;
        eVar.getClass();
        return eVar.n();
    }

    public d(C3175b c3175b) {
        this.f6135g = c3175b;
    }
}
