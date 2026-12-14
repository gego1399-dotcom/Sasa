package ae;

/* loaded from: classes3.dex */
public final class e extends i {

    /* renamed from: e, reason: collision with root package name */
    public int f19920e;

    public e(Object obj, Object obj2, g gVar, g gVar2) {
        super(obj, obj2, gVar, gVar2);
        this.f19920e = -1;
    }

    @Override // ae.g
    public final boolean d() {
        return false;
    }

    @Override // ae.i
    public final i l(Object obj, Object obj2, g gVar, g gVar2) {
        if (obj == null) {
            obj = this.f19922a;
        }
        if (obj2 == null) {
            obj2 = this.f19923b;
        }
        if (gVar == null) {
            gVar = this.f19924c;
        }
        if (gVar2 == null) {
            gVar2 = this.f19925d;
        }
        return new e(obj, obj2, gVar, gVar2);
    }

    @Override // ae.i
    public final int n() {
        return 2;
    }

    @Override // ae.i
    public final void r(i iVar) {
        if (this.f19920e != -1) {
            throw new IllegalStateException("Can't set left after using size");
        }
        this.f19924c = iVar;
    }

    @Override // ae.g
    public final int size() {
        if (this.f19920e == -1) {
            this.f19920e = this.f19925d.size() + this.f19924c.size() + 1;
        }
        return this.f19920e;
    }
}
