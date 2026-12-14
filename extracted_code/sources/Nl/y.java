package Nl;

import Vl.C1015f;
import java.net.SocketTimeoutException;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class y extends C1015f {
    public final /* synthetic */ z m;

    public y(z zVar) {
        this.m = zVar;
    }

    @Override // Vl.C1015f
    public final void k() {
        this.m.e(EnumC0630b.CANCEL);
        r rVar = this.m.f10983b;
        synchronized (rVar) {
            long j10 = rVar.n;
            long j11 = rVar.m;
            if (j10 < j11) {
                return;
            }
            rVar.m = j11 + 1;
            rVar.f10944o = System.nanoTime() + 1000000000;
            Unit unit = Unit.INSTANCE;
            rVar.f10939h.c(new Tl.e(2, A.B.q(new StringBuilder(), rVar.f10934c, " ping"), rVar), 0L);
        }
    }

    public final void l() {
        if (j()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
