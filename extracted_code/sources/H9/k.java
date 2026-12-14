package H9;

import L.C0572o;
import L.u;
import L.z;
import T0.C0935w0;
import a0.C1067V;
import android.view.ActionMode;
import androidx.lifecycle.Z;
import dl.E0;
import e0.DialogC3145w0;
import gl.l0;
import h0.H;
import h0.H0;
import mi.C4321x0;
import r0.t;
import u1.p;
import u1.r;

/* loaded from: classes3.dex */
public final class k implements H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6268b;

    public /* synthetic */ k(int i10, Object obj) {
        this.f6267a = i10;
        this.f6268b = obj;
    }

    @Override // h0.H
    public final void dispose() {
        switch (this.f6267a) {
            case 0:
                l lVar = (l) this.f6268b;
                E0 e02 = lVar.f6276H;
                if (e02 != null) {
                    e02.b(null);
                }
                E0 e03 = lVar.f6277I;
                if (e03 != null) {
                    e03.b(null);
                }
                E0 e04 = lVar.f6278J;
                if (e04 != null) {
                    e04.b(null);
                }
                l0 l0Var = lVar.f6279K;
                G9.g gVar = new G9.g();
                l0Var.getClass();
                l0Var.j(null, gVar);
                break;
            case 1:
                ((C0572o) this.f6268b).f9485d = null;
                break;
            case 2:
                z zVar = (z) this.f6268b;
                A6.c cVar = zVar.f9510c;
                if (cVar != null) {
                    cVar.f654a = false;
                }
                zVar.f9510c = null;
                break;
            case 3:
                ((u) this.f6268b).f9505f = true;
                break;
            case 4:
                ((C1067V) this.f6268b).p();
                break;
            case 5:
                ((C0935w0) this.f6268b).f15488b.invoke();
                break;
            case 6:
                U.g gVar2 = (U.g) this.f6268b;
                t tVar = gVar2.f15922e;
                C4321x0 c4321x0 = tVar.f54490h;
                if (c4321x0 != null) {
                    c4321x0.c();
                }
                tVar.a();
                ActionMode actionMode = gVar2.f15925h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                gVar2.f15925h = null;
                break;
            case 7:
                W.b bVar = (W.b) ((H0) ((W.c) this.f6268b).f17206c).getValue();
                if (bVar != null) {
                    bVar.close();
                    break;
                }
                break;
            case 8:
                DialogC3145w0 dialogC3145w0 = (DialogC3145w0) this.f6268b;
                dialogC3145w0.dismiss();
                dialogC3145w0.f43787h.d();
                break;
            case 9:
                p pVar = (p) this.f6268b;
                pVar.dismiss();
                pVar.f55347h.d();
                break;
            default:
                r rVar = (r) this.f6268b;
                rVar.d();
                rVar.getClass();
                Z.f(rVar, null);
                rVar.n.removeViewImmediate(rVar);
                break;
        }
    }
}
