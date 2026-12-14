package Ye;

import ci.C1611G;
import ci.C1624g;
import ci.C1632k;
import ci.J;
import ci.r;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final /* synthetic */ class l implements jc.d, jc.b, jc.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18796a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f18797b;

    public /* synthetic */ l(q qVar, int i10) {
        this.f18796a = i10;
        this.f18797b = qVar;
    }

    @Override // jc.c
    public void a(lc.f fVar) {
        this.f18797b.getClass();
    }

    @Override // jc.d
    public boolean d(lc.f fVar) {
        switch (this.f18796a) {
            case 0:
                q qVar = this.f18797b;
                C1632k c1632k = qVar.f18829q;
                if (c1632k != null) {
                    if (c1632k.f23964s.b(((C1611G) ((HashMap) qVar.f18824j.f17034c).get(fVar)).f23782d)) {
                    }
                }
                break;
            default:
                q qVar2 = this.f18797b;
                C1624g c1624g = qVar2.f18828p;
                if (c1624g != null) {
                    c1624g.e((We.a) ((HashMap) qVar2.m.f17034c).get(fVar));
                    break;
                }
                break;
        }
        return false;
    }

    @Override // jc.b
    public void i(lc.f fVar) {
        switch (this.f18796a) {
            case 1:
                q qVar = this.f18797b;
                C1632k c1632k = qVar.f18830r;
                if (c1632k != null) {
                    C1611G c1611g = (C1611G) ((HashMap) qVar.f18824j.f17034c).get(fVar);
                    J j10 = c1632k.f23964s;
                    j10.f23802d.a(c1611g.f23782d, new r(6));
                    break;
                }
                break;
            default:
                this.f18797b.getClass();
                break;
        }
    }
}
