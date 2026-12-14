package nc;

import android.os.Bundle;
import java.util.Iterator;
import y.C5259b;
import y.C5263f;

/* loaded from: classes.dex */
public final class r extends AbstractC4423x {

    /* renamed from: c, reason: collision with root package name */
    public final C5263f f52796c;

    /* renamed from: d, reason: collision with root package name */
    public final C5263f f52797d;

    /* renamed from: e, reason: collision with root package name */
    public long f52798e;

    public r(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52797d = new C5263f(0);
        this.f52796c = new C5263f(0);
    }

    public final void C(long j10, String str) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (str == null || str.length() == 0) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Ad unit id must be a non-empty string");
        } else {
            C4384g0 c4384g0 = c4390i0.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(new RunnableC4365a(this, str, j10, 0));
        }
    }

    public final void D(long j10, String str) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (str == null || str.length() == 0) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Ad unit id must be a non-empty string");
        } else {
            C4384g0 c4384g0 = c4390i0.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(new RunnableC4365a(this, str, j10, 1));
        }
    }

    public final void E(long j10) {
        Y0 y02 = ((C4390i0) this.f50144b).m;
        C4390i0.l(y02);
        V0 F5 = y02.F(false);
        C5263f c5263f = this.f52796c;
        Iterator it = ((C5259b) c5263f.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            G(str, j10 - ((Long) c5263f.get(str)).longValue(), F5);
        }
        if (!c5263f.isEmpty()) {
            F(j10 - this.f52798e, F5);
        }
        H(j10);
    }

    public final void F(long j10, V0 v02) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (v02 == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52434o.b("Not logging ad exposure. No active activity");
        } else if (j10 < 1000) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52434o.c(Long.valueOf(j10), "Not logging ad exposure. Less than 1000 ms. exposure");
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j10);
            K1.w0(v02, bundle, true);
            O0 o02 = c4390i0.n;
            C4390i0.l(o02);
            o02.I("am", "_xa", bundle);
        }
    }

    public final void G(String str, long j10, V0 v02) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (v02 == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52434o.b("Not logging ad unit exposure. No active activity");
        } else {
            if (j10 < 1000) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52434o.c(Long.valueOf(j10), "Not logging ad unit exposure. Less than 1000 ms. exposure");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j10);
            K1.w0(v02, bundle, true);
            O0 o02 = c4390i0.n;
            C4390i0.l(o02);
            o02.I("am", "_xu", bundle);
        }
    }

    public final void H(long j10) {
        C5263f c5263f = this.f52796c;
        Iterator it = ((C5259b) c5263f.keySet()).iterator();
        while (it.hasNext()) {
            c5263f.put((String) it.next(), Long.valueOf(j10));
        }
        if (c5263f.isEmpty()) {
            return;
        }
        this.f52798e = j10;
    }
}
