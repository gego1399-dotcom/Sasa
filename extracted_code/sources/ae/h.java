package ae;

/* loaded from: classes3.dex */
public final class h extends i {
    @Override // ae.g
    public final boolean d() {
        return true;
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
        return new h(obj, obj2, gVar, gVar2);
    }

    @Override // ae.i
    public final int n() {
        return 1;
    }

    @Override // ae.g
    public final int size() {
        return this.f19925d.size() + this.f19924c.size() + 1;
    }
}
