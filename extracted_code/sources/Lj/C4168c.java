package lj;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dc.C2912h0;
import java.util.logging.Level;
import mj.InterfaceC4326a;

/* renamed from: lj.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4168c implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51483a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f51484b;

    public /* synthetic */ C4168c(h hVar, int i10) {
        this.f51483a = i10;
        this.f51484b = hVar;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f51483a) {
            case 0:
                this.f51484b.a("transport", objArr);
                break;
            case 1:
                C2912h0 c2912h0 = this.f51484b.f51503o;
                Object obj = objArr[0];
                try {
                    if (obj instanceof String) {
                        c2912h0.n((String) obj);
                    } else if (obj instanceof byte[]) {
                        c2912h0.o((byte[]) obj);
                    }
                    break;
                } catch (tj.b e10) {
                    h.f51491r.fine("error while decoding the packet: " + e10.getMessage());
                    return;
                }
            case 2:
                Exception exc = (Exception) objArr[0];
                h hVar = this.f51484b;
                hVar.getClass();
                h.f51491r.log(Level.FINE, UiComponentContainer.RESULT_ERROR, (Throwable) exc);
                hVar.a(UiComponentContainer.RESULT_ERROR, exc);
                break;
            default:
                String str = (String) objArr[0];
                h.f51491r.fine("onclose");
                h hVar2 = this.f51484b;
                hVar2.g();
                hVar2.f51497g.f50719c = 0;
                hVar2.f51505q = 1;
                hVar2.a("close", str);
                if (hVar2.f51492b && !hVar2.f51493c) {
                    hVar2.i();
                    break;
                }
                break;
        }
    }
}
