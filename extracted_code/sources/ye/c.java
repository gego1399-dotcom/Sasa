package Ye;

import ci.C1611G;
import ci.C1632k;
import ci.J;
import ci.r;

/* loaded from: classes3.dex */
public final class c implements jc.d, jc.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f18741a;

    public /* synthetic */ c(k kVar) {
        this.f18741a = kVar;
    }

    @Override // jc.d
    public boolean d(lc.f fVar) {
        k kVar = this.f18741a;
        C1632k c1632k = kVar.f18794q;
        if (c1632k != null) {
            return c1632k.f23964s.b(((C1611G) kVar.f18789j.f18754b.get(fVar)).f23782d);
        }
        return false;
    }

    @Override // jc.b
    public void i(lc.f fVar) {
        k kVar = this.f18741a;
        C1632k c1632k = kVar.f18795r;
        if (c1632k != null) {
            C1611G c1611g = (C1611G) kVar.f18789j.f18754b.get(fVar);
            J j10 = c1632k.f23964s;
            j10.f23802d.a(c1611g.f23782d, new r(6));
        }
    }
}
