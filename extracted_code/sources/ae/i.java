package ae;

import java.util.Comparator;

/* loaded from: classes3.dex */
public abstract class i implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f19922a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f19923b;

    /* renamed from: c, reason: collision with root package name */
    public g f19924c;

    /* renamed from: d, reason: collision with root package name */
    public final g f19925d;

    public i(Object obj, Object obj2, g gVar, g gVar2) {
        this.f19922a = obj;
        this.f19923b = obj2;
        f fVar = f.f19921a;
        this.f19924c = gVar == null ? fVar : gVar;
        this.f19925d = gVar2 == null ? fVar : gVar2;
    }

    @Override // ae.g
    public final g a() {
        return this.f19924c;
    }

    @Override // ae.g
    public final void c(com.bumptech.glide.d dVar) {
        this.f19924c.c(dVar);
        dVar.Q(this.f19922a, this.f19923b);
        this.f19925d.c(dVar);
    }

    @Override // ae.g
    public final g e(Object obj, Object obj2, Comparator comparator) {
        int compare = comparator.compare(obj, this.f19922a);
        return (compare < 0 ? l(null, null, this.f19924c.e(obj, obj2, comparator), null) : compare == 0 ? l(obj, obj2, null, null) : l(null, null, null, this.f19925d.e(obj, obj2, comparator))).m();
    }

    @Override // ae.g
    public final g f(Object obj, Comparator comparator) {
        i l10;
        if (comparator.compare(obj, this.f19922a) < 0) {
            i o3 = (this.f19924c.isEmpty() || this.f19924c.d() || ((i) this.f19924c).f19924c.d()) ? this : o();
            l10 = o3.l(null, null, o3.f19924c.f(obj, comparator), null);
        } else {
            i q5 = this.f19924c.d() ? q() : this;
            g gVar = q5.f19925d;
            if (!gVar.isEmpty() && !gVar.d() && !((i) gVar).f19924c.d()) {
                q5 = q5.j();
                if (q5.f19924c.a().d()) {
                    q5 = q5.q().j();
                }
            }
            g gVar2 = q5.f19925d;
            if (comparator.compare(obj, q5.f19922a) == 0) {
                if (gVar2.isEmpty()) {
                    return f.f19921a;
                }
                g h6 = gVar2.h();
                q5 = q5.l(h6.getKey(), h6.getValue(), null, ((i) gVar2).p());
            }
            l10 = q5.l(null, null, null, q5.f19925d.f(obj, comparator));
        }
        return l10.m();
    }

    @Override // ae.g
    public final g g() {
        return this.f19925d;
    }

    @Override // ae.g
    public final Object getKey() {
        return this.f19922a;
    }

    @Override // ae.g
    public final Object getValue() {
        return this.f19923b;
    }

    @Override // ae.g
    public final g h() {
        return this.f19924c.isEmpty() ? this : this.f19924c.h();
    }

    @Override // ae.g
    public final g i() {
        g gVar = this.f19925d;
        return gVar.isEmpty() ? this : gVar.i();
    }

    @Override // ae.g
    public final boolean isEmpty() {
        return false;
    }

    public final i j() {
        g gVar = this.f19924c;
        g b7 = gVar.b(gVar.d() ? 2 : 1, null, null);
        g gVar2 = this.f19925d;
        return b(d() ? 2 : 1, b7, gVar2.b(gVar2.d() ? 2 : 1, null, null));
    }

    @Override // ae.g
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final i b(int i10, g gVar, g gVar2) {
        if (gVar == null) {
            gVar = this.f19924c;
        }
        if (gVar2 == null) {
            gVar2 = this.f19925d;
        }
        Object obj = this.f19922a;
        Object obj2 = this.f19923b;
        return i10 == 1 ? new h(obj, obj2, gVar, gVar2) : new e(obj, obj2, gVar, gVar2);
    }

    public abstract i l(Object obj, Object obj2, g gVar, g gVar2);

    public final i m() {
        g gVar = this.f19925d;
        i iVar = (!gVar.d() || this.f19924c.d()) ? this : (i) gVar.b(n(), b(1, null, ((i) gVar).f19924c), null);
        if (iVar.f19924c.d() && ((i) iVar.f19924c).f19924c.d()) {
            iVar = iVar.q();
        }
        return (iVar.f19924c.d() && iVar.f19925d.d()) ? iVar.j() : iVar;
    }

    public abstract int n();

    public final i o() {
        i j10 = j();
        g gVar = j10.f19925d;
        if (!gVar.a().d()) {
            return j10;
        }
        i l10 = j10.l(null, null, null, ((i) gVar).q());
        g gVar2 = l10.f19925d;
        return ((i) gVar2.b(l10.n(), l10.b(1, null, ((i) gVar2).f19924c), null)).j();
    }

    public final g p() {
        if (this.f19924c.isEmpty()) {
            return f.f19921a;
        }
        i o3 = (this.f19924c.d() || this.f19924c.a().d()) ? this : o();
        return o3.l(null, null, ((i) o3.f19924c).p(), null).m();
    }

    public final i q() {
        return (i) this.f19924c.b(n(), null, b(1, ((i) this.f19924c).f19925d, null));
    }

    public void r(i iVar) {
        this.f19924c = iVar;
    }
}
