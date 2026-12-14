package lj;

import dc.RunnableC2926o0;
import java.util.logging.Level;
import java.util.logging.Logger;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f51513b;

    public /* synthetic */ m(o oVar, int i10) {
        this.f51512a = i10;
        this.f51513b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51512a) {
            case 0:
                if (!this.f51513b.f51518b) {
                    o oVar = this.f51513b;
                    h hVar = oVar.f51520d;
                    if (!hVar.f51494d) {
                        if (oVar.f51522f == null) {
                            oVar.f51522f = new l(oVar, hVar);
                        }
                        h hVar2 = this.f51513b.f51520d;
                        hVar2.getClass();
                        C4979a.a(new RunnableC2926o0(9, hVar2, (Object) null));
                        o oVar2 = this.f51513b;
                        if (3 == oVar2.f51520d.f51505q) {
                            o.f51517i.fine("transport is open - connecting");
                            tj.e eVar = new tj.e(0);
                            eVar.f55244c = oVar2.f51519c;
                            oVar2.f51520d.h(eVar);
                            break;
                        }
                    }
                }
                break;
            default:
                if (this.f51513b.f51518b) {
                    Logger logger = o.f51517i;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine("performing disconnect (" + this.f51513b.f51519c + ")");
                    }
                    o oVar3 = this.f51513b;
                    tj.e eVar2 = new tj.e(1);
                    eVar2.f55244c = oVar3.f51519c;
                    oVar3.f51520d.h(eVar2);
                }
                this.f51513b.g();
                if (this.f51513b.f51518b) {
                    this.f51513b.i("io client disconnect");
                    break;
                }
                break;
        }
    }
}
