package lj;

import A.B;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dc.RunnableC2926o0;
import io.flutter.plugin.platform.y;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mj.InterfaceC4326a;

/* renamed from: lj.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4169d implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51486b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51487c;

    public /* synthetic */ C4169d(RunnableC2926o0 runnableC2926o0, h hVar, int i10) {
        this.f51485a = i10;
        this.f51487c = runnableC2926o0;
        this.f51486b = hVar;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f51485a) {
            case 0:
                h hVar = (h) this.f51486b;
                h.f51491r.fine("open");
                hVar.g();
                hVar.f51505q = 3;
                hVar.a("open", new Object[0]);
                g gVar = hVar.m;
                LinkedList linkedList = hVar.f51501k;
                C4168c c4168c = new C4168c(hVar, 1);
                gVar.c("data", c4168c);
                linkedList.add(new i(gVar, "data", c4168c));
                C4168c c4168c2 = new C4168c(hVar, 2);
                gVar.c(UiComponentContainer.RESULT_ERROR, c4168c2);
                linkedList.add(new i(gVar, UiComponentContainer.RESULT_ERROR, c4168c2));
                C4168c c4168c3 = new C4168c(hVar, 3);
                gVar.c("close", c4168c3);
                linkedList.add(new i(gVar, "close", c4168c3));
                hVar.f51503o.f42120c = new f(hVar);
                y yVar = (y) ((RunnableC2926o0) this.f51487c).f42192b;
                if (yVar != null) {
                    yVar.e(null);
                    break;
                }
                break;
            case 1:
                y yVar2 = (y) ((RunnableC2926o0) this.f51487c).f42192b;
                h hVar2 = (h) this.f51486b;
                Object obj = objArr.length > 0 ? objArr[0] : null;
                h.f51491r.fine("connect_error");
                hVar2.g();
                hVar2.f51505q = 1;
                hVar2.a(UiComponentContainer.RESULT_ERROR, obj);
                if (yVar2 == null) {
                    if (!hVar2.f51494d && hVar2.f51492b && hVar2.f51497g.f50719c == 0) {
                        hVar2.i();
                        break;
                    }
                } else {
                    yVar2.e(new p("Connection error", obj instanceof Exception ? (Exception) obj : null));
                    break;
                }
                break;
            default:
                nj.n nVar = (nj.n) objArr[0];
                nj.n[] nVarArr = (nj.n[]) this.f51486b;
                nj.n nVar2 = nVarArr[0];
                if (nVar2 != null && !nVar.f53181c.equals(nVar2.f53181c)) {
                    Logger logger = nj.k.f53142B;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(B.o("'", nVar.f53181c, "' works - aborting '", nVarArr[0].f53181c, "'"));
                    }
                    ((nj.e) this.f51487c).call(new Object[0]);
                    break;
                }
                break;
        }
    }

    public C4169d(nj.n[] nVarArr, nj.e eVar) {
        this.f51485a = 2;
        this.f51486b = nVarArr;
        this.f51487c = eVar;
    }
}
