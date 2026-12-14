package nj;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mj.InterfaceC4326a;
import org.json.JSONException;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class f implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53128a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f53129b;

    public /* synthetic */ f(k kVar, int i10) {
        this.f53128a = i10;
        this.f53129b = kVar;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f53128a) {
            case 0:
                this.f53129b.m();
                break;
            case 1:
                this.f53129b.j("transport close", null);
                break;
            case 2:
                this.f53129b.k(objArr.length > 0 ? (Exception) objArr[0] : null);
                break;
            case 3:
                pj.d dVar = objArr.length > 0 ? (pj.d) objArr[0] : null;
                Logger logger = k.f53142B;
                k kVar = this.f53129b;
                int i10 = kVar.f53144A;
                if (i10 != 1 && i10 != 2 && i10 != 3) {
                    if (logger.isLoggable(Level.FINE)) {
                        int i11 = kVar.f53144A;
                        StringBuilder sb2 = new StringBuilder("packet received with socket readyState '");
                        sb2.append(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "null" : "CLOSED" : "CLOSING" : "OPEN" : "OPENING");
                        sb2.append("'");
                        logger.fine(sb2.toString());
                        break;
                    }
                } else {
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(String.format("socket received: type '%s', data '%s'", dVar.f54027a, dVar.f54028b));
                    }
                    kVar.a("packet", dVar);
                    kVar.a("heartbeat", new Object[0]);
                    String str = dVar.f54027a;
                    Object obj = dVar.f54028b;
                    if ("open".equals(str)) {
                        try {
                            kVar.l(new F3.c((String) obj));
                            break;
                        } catch (JSONException e10) {
                            kVar.a(UiComponentContainer.RESULT_ERROR, new C4435a(e10));
                            return;
                        }
                    } else if ("ping".equals(str)) {
                        kVar.a("ping", new Object[0]);
                        C4979a.a(new d(kVar, 0));
                        break;
                    } else if (UiComponentContainer.RESULT_ERROR.equals(str)) {
                        C4435a c4435a = new C4435a("server error");
                        c4435a.f53112a = obj;
                        kVar.k(c4435a);
                        break;
                    } else if ("message".equals(str)) {
                        kVar.a("data", obj);
                        kVar.a("message", obj);
                        break;
                    }
                }
                break;
            default:
                k kVar2 = this.f53129b;
                LinkedList linkedList = kVar2.f53160s;
                for (int i12 = 0; i12 < kVar2.f53151h; i12++) {
                    linkedList.poll();
                }
                kVar2.f53151h = 0;
                if (linkedList.size() == 0) {
                    kVar2.a("drain", new Object[0]);
                    break;
                } else {
                    kVar2.i();
                    break;
                }
        }
    }
}
