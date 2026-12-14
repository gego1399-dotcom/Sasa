package nj;

import dc.RunnableC2926o0;
import java.util.logging.Level;
import java.util.logging.Logger;
import mj.InterfaceC4326a;
import oj.AbstractC4531b;
import oj.RunnableC4534e;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class g implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53130a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53131b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f53130a = i10;
        this.f53131b = obj;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f53130a) {
            case 0:
                h hVar = (h) this.f53131b;
                String str = hVar.f53133b;
                n[] nVarArr = hVar.f53134c;
                k kVar = hVar.f53135d;
                if (!hVar.f53132a[0]) {
                    pj.d dVar = (pj.d) objArr[0];
                    if (!"pong".equals(dVar.f54027a) || !"probe".equals(dVar.f54028b)) {
                        Logger logger = k.f53142B;
                        if (logger.isLoggable(Level.FINE)) {
                            logger.fine("probe transport '" + str + "' failed");
                        }
                        C4435a c4435a = new C4435a("probe error");
                        String str2 = nVarArr[0].f53181c;
                        kVar.a("upgradeError", c4435a);
                        break;
                    } else {
                        Logger logger2 = k.f53142B;
                        Level level = Level.FINE;
                        if (logger2.isLoggable(level)) {
                            logger2.fine("probe transport '" + str + "' pong");
                        }
                        kVar.f53148e = true;
                        kVar.a("upgrading", nVarArr[0]);
                        n nVar = nVarArr[0];
                        if (nVar != null) {
                            "websocket".equals(nVar.f53181c);
                            if (logger2.isLoggable(level)) {
                                logger2.fine("pausing current transport '" + kVar.f53161t.f53181c + "'");
                            }
                            AbstractC4531b abstractC4531b = (AbstractC4531b) kVar.f53161t;
                            g3.n nVar2 = new g3.n(28, this);
                            abstractC4531b.getClass();
                            C4979a.a(new RunnableC2926o0(29, abstractC4531b, nVar2));
                            break;
                        }
                    }
                }
                break;
            case 1:
                AbstractC4531b.f53565p.fine("writing close packet");
                ((AbstractC4531b) this.f53131b).i(new pj.d[]{new pj.d(null, "close")});
                break;
            default:
                C4979a.a(new RunnableC4534e(0, this));
                break;
        }
    }
}
