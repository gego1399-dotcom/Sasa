package D4;

import android.webkit.WebMessage;
import android.webkit.WebMessagePort;

/* loaded from: classes3.dex */
public final class t extends WebMessagePort.WebMessageCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4.d f3330a;

    public t(C4.d dVar) {
        this.f3330a = dVar;
    }

    @Override // android.webkit.WebMessagePort.WebMessageCallback
    public final void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
        C4.o[] oVarArr;
        u uVar = new u(webMessagePort);
        String data = webMessage.getData();
        WebMessagePort[] ports = webMessage.getPorts();
        if (ports == null) {
            oVarArr = null;
        } else {
            C4.o[] oVarArr2 = new C4.o[ports.length];
            for (int i10 = 0; i10 < ports.length; i10++) {
                oVarArr2[i10] = new u(ports[i10]);
            }
            oVarArr = oVarArr2;
        }
        this.f3330a.onMessage(uVar, new C4.n(data, oVarArr));
    }
}
