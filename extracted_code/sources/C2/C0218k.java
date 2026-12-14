package C2;

import android.os.Handler;
import android.os.Message;
import ci.C1636m;
import java.util.Iterator;
import z2.C5386l;

/* renamed from: C2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0218k implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2350a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2351b;

    public /* synthetic */ C0218k(int i10, Object obj) {
        this.f2350a = i10;
        this.f2351b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f2350a) {
            case 0:
                C0223p c0223p = (C0223p) this.f2351b;
                InterfaceC0221n interfaceC0221n = c0223p.f2361c;
                interfaceC0221n.getClass();
                Iterator it = c0223p.f2362d.iterator();
                while (it.hasNext()) {
                    C0222o c0222o = (C0222o) it.next();
                    if (!c0222o.f2358d && c0222o.f2357c) {
                        C5386l b7 = c0222o.f2356b.b();
                        c0222o.f2356b = new C1636m();
                        c0222o.f2357c = false;
                        interfaceC0221n.a(c0222o.f2355a, b7);
                    }
                    K k10 = c0223p.f2360b;
                    k10.getClass();
                    if (k10.f2281a.hasMessages(1)) {
                        break;
                    }
                }
                break;
            default:
                G g8 = (G) this.f2351b;
                g8.getClass();
                int i10 = message.what;
                if (i10 == 1) {
                    ((C) g8.f2272g).a();
                    break;
                } else if (i10 == 2) {
                    ((D) g8.f2273h).a();
                    break;
                } else if (i10 == 3) {
                    ((E) g8.f2274i).a();
                    break;
                } else if (i10 == 4) {
                    ((F) g8.f2275j).a();
                    break;
                }
                break;
        }
        return true;
    }
}
