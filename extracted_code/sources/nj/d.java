package nj;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dc.RunnableC2926o0;
import java.util.ArrayList;
import java.util.logging.Logger;
import mj.InterfaceC4326a;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f53123b;

    public /* synthetic */ d(k kVar, int i10) {
        this.f53122a = i10;
        this.f53123b = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f53122a;
        int i11 = 0;
        Object[] objArr = 0;
        k kVar = this.f53123b;
        switch (i10) {
            case 0:
                kVar.getClass();
                kVar.n(new pj.d(null, "pong"));
                break;
            case 1:
                C4979a.a(new g3.n(27, this));
                break;
            case 2:
                Logger logger = k.f53142B;
                kVar.j("forced close", null);
                k.f53142B.fine("socket closing - telling transport to close");
                n nVar = kVar.f53161t;
                nVar.getClass();
                C4979a.a(new l(nVar, 1));
                break;
            case 3:
                int i12 = kVar.f53144A;
                int i13 = 2;
                if (i12 == 1 || i12 == 2) {
                    kVar.f53144A = 3;
                    d dVar = new d(kVar, i13);
                    InterfaceC4326a[] interfaceC4326aArr = new InterfaceC4326a[1];
                    interfaceC4326aArr[0] = new e(i11, kVar, dVar, interfaceC4326aArr);
                    RunnableC2926o0 runnableC2926o0 = new RunnableC2926o0(26, kVar, interfaceC4326aArr, objArr == true ? 1 : 0);
                    if (kVar.f53160s.size() <= 0) {
                        if (!kVar.f53148e) {
                            dVar.run();
                            break;
                        } else {
                            runnableC2926o0.run();
                            break;
                        }
                    } else {
                        kVar.d("drain", new e(this, runnableC2926o0, dVar));
                        break;
                    }
                }
            case 4:
                kVar.a(UiComponentContainer.RESULT_ERROR, new C4435a("No transports available"));
                break;
            default:
                kVar.getClass();
                ArrayList arrayList = kVar.f53156o;
                if (arrayList.size() != 0) {
                    String str = (String) arrayList.get(0);
                    kVar.f53144A = 1;
                    n h6 = kVar.h(str);
                    k.g(kVar, h6);
                    C4979a.a(new l(h6, 0));
                    break;
                } else {
                    C4979a.b(new d(kVar, 4));
                    break;
                }
        }
    }
}
