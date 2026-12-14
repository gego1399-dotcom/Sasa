package nj;

import dc.RunnableC2926o0;
import java.util.logging.Level;
import java.util.logging.Logger;
import mj.InterfaceC4326a;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class h implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f53132a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f53133b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n[] f53134c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f53135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable[] f53136e;

    public h(boolean[] zArr, String str, n[] nVarArr, k kVar, Runnable[] runnableArr) {
        this.f53132a = zArr;
        this.f53133b = str;
        this.f53134c = nVarArr;
        this.f53135d = kVar;
        this.f53136e = runnableArr;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        if (this.f53132a[0]) {
            return;
        }
        Logger logger = k.f53142B;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("probe transport '" + this.f53133b + "' opened");
        }
        pj.d dVar = new pj.d("probe", "ping");
        n[] nVarArr = this.f53134c;
        n nVar = nVarArr[0];
        nVar.getClass();
        C4979a.a(new RunnableC2926o0(27, nVar, new pj.d[]{dVar}));
        nVarArr[0].d("packet", new g(0, this));
    }
}
