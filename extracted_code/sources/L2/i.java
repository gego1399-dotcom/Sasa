package L2;

import B.V0;
import C2.AbstractC0209b;
import C2.P;
import F2.D;
import F2.F;
import F2.InterfaceC0374g;
import F2.InterfaceC0375h;
import M2.u;
import P4.y;
import a4.C1123a;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import c3.AbstractC1557a;
import c3.C1550C;
import c3.C1575t;
import c3.InterfaceC1548A;
import d3.C2858i;
import de.C2960k;
import g3.r;
import g3.s;
import h3.AbstractC3545b;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import z2.AbstractC5399z;
import z2.C5394u;
import z2.C5395v;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class i extends AbstractC1557a {

    /* renamed from: A, reason: collision with root package name */
    public g3.p f9588A;

    /* renamed from: B, reason: collision with root package name */
    public F f9589B;

    /* renamed from: C, reason: collision with root package name */
    public IOException f9590C;

    /* renamed from: D, reason: collision with root package name */
    public Handler f9591D;

    /* renamed from: E, reason: collision with root package name */
    public Uri f9592E;

    /* renamed from: F, reason: collision with root package name */
    public final Uri f9593F;

    /* renamed from: G, reason: collision with root package name */
    public M2.c f9594G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f9595H;

    /* renamed from: I, reason: collision with root package name */
    public long f9596I;

    /* renamed from: J, reason: collision with root package name */
    public long f9597J;

    /* renamed from: K, reason: collision with root package name */
    public long f9598K;

    /* renamed from: L, reason: collision with root package name */
    public int f9599L;

    /* renamed from: M, reason: collision with root package name */
    public long f9600M;

    /* renamed from: N, reason: collision with root package name */
    public int f9601N;

    /* renamed from: O, reason: collision with root package name */
    public C5398y f9602O;

    /* renamed from: P, reason: collision with root package name */
    public C5394u f9603P;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f9604h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC0374g f9605i;

    /* renamed from: j, reason: collision with root package name */
    public final E6.m f9606j;

    /* renamed from: k, reason: collision with root package name */
    public final C1123a f9607k;

    /* renamed from: l, reason: collision with root package name */
    public final O2.i f9608l;
    public final x5.f m;
    public final V0 n;

    /* renamed from: o, reason: collision with root package name */
    public final long f9609o;

    /* renamed from: p, reason: collision with root package name */
    public final long f9610p;

    /* renamed from: q, reason: collision with root package name */
    public final O2.e f9611q;

    /* renamed from: r, reason: collision with root package name */
    public final r f9612r;

    /* renamed from: s, reason: collision with root package name */
    public final e f9613s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f9614t;
    public final SparseArray u;

    /* renamed from: v, reason: collision with root package name */
    public final d f9615v;

    /* renamed from: w, reason: collision with root package name */
    public final d f9616w;

    /* renamed from: x, reason: collision with root package name */
    public final e f9617x;

    /* renamed from: y, reason: collision with root package name */
    public final g3.q f9618y;

    /* renamed from: z, reason: collision with root package name */
    public InterfaceC0375h f9619z;

    static {
        AbstractC5399z.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [L2.d] */
    /* JADX WARN: Type inference failed for: r2v12, types: [L2.d] */
    public i(C5398y c5398y, InterfaceC0374g interfaceC0374g, r rVar, E6.m mVar, C1123a c1123a, O2.i iVar, x5.f fVar, long j10, long j11) {
        this.f9602O = c5398y;
        this.f9603P = c5398y.f58973c;
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        Uri uri = c5395v.f58964a;
        this.f9592E = uri;
        this.f9593F = uri;
        this.f9594G = null;
        this.f9605i = interfaceC0374g;
        this.f9612r = rVar;
        this.f9606j = mVar;
        this.f9608l = iVar;
        this.m = fVar;
        this.f9609o = j10;
        this.f9610p = j11;
        this.f9607k = c1123a;
        this.n = new V0(10);
        this.f9604h = false;
        this.f9611q = a(null);
        this.f9614t = new Object();
        this.u = new SparseArray();
        this.f9617x = new e(this);
        this.f9600M = -9223372036854775807L;
        this.f9598K = -9223372036854775807L;
        this.f9613s = new e(this);
        this.f9618y = new e(this);
        final int i10 = 0;
        this.f9615v = new Runnable(this) { // from class: L2.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f9573b;

            {
                this.f9573b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f9573b.D();
                        break;
                    default:
                        i iVar2 = this.f9573b;
                        iVar2.getClass();
                        try {
                            iVar2.B(false);
                            break;
                        } catch (Exception e10) {
                            iVar2.f9590C = new IOException(e10);
                        }
                }
            }
        };
        final int i11 = 1;
        this.f9616w = new Runnable(this) { // from class: L2.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f9573b;

            {
                this.f9573b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        this.f9573b.D();
                        break;
                    default:
                        i iVar2 = this.f9573b;
                        iVar2.getClass();
                        try {
                            iVar2.B(false);
                            break;
                        } catch (Exception e10) {
                            iVar2.f9590C = new IOException(e10);
                        }
                }
            }
        };
    }

    public static boolean x(M2.h hVar) {
        List list = hVar.f10096c;
        for (int i10 = 0; i10 < list.size(); i10++) {
            int i11 = ((M2.a) list.get(i10)).f10054b;
            if (i11 == 1 || i11 == 2) {
                return true;
            }
        }
        return false;
    }

    public final void A(IOException iOException) {
        AbstractC0209b.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f9598K = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        B(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0204 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(boolean r43) {
        /*
            Method dump skipped, instructions count: 1309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.i.B(boolean):void");
    }

    public final void C(u uVar, r rVar) {
        InterfaceC0375h interfaceC0375h = this.f9619z;
        Uri parse = Uri.parse(uVar.f10139c);
        Map map = Collections.EMPTY_MAP;
        y.s(parse, "The uri must be set.");
        this.f9588A.f(new s(interfaceC0375h, new F2.l(parse, 0L, 1, null, map, 0L, -1L, null, 1), 5, rVar), new h(0, this), 1);
    }

    public final void D() {
        Uri uri;
        this.f9591D.removeCallbacks(this.f9615v);
        if (this.f9588A.c()) {
            return;
        }
        if (this.f9588A.d()) {
            this.f9595H = true;
            return;
        }
        synchronized (this.f9614t) {
            uri = this.f9592E;
        }
        this.f9595H = false;
        Map map = Collections.EMPTY_MAP;
        y.s(uri, "The uri must be set.");
        s sVar = new s(this.f9619z, new F2.l(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, this.f9612r);
        e eVar = this.f9613s;
        this.m.getClass();
        this.f9588A.f(sVar, eVar, 3);
    }

    @Override // c3.AbstractC1557a
    public final InterfaceC1548A b(C1550C c1550c, g3.b bVar, long j10) {
        int intValue = ((Integer) c1550c.f23255a).intValue() - this.f9601N;
        O2.e a2 = a(c1550c);
        O2.e eVar = new O2.e(this.f23384d.f11048c, 0, c1550c);
        int i10 = this.f9601N + intValue;
        M2.c cVar = this.f9594G;
        F f6 = this.f9589B;
        long j11 = this.f9598K;
        J2.i iVar = this.f23387g;
        iVar.getClass();
        c cVar2 = new c(i10, cVar, this.n, intValue, this.f9606j, f6, this.f9608l, eVar, this.m, a2, j11, this.f9618y, bVar, this.f9607k, this.f9617x, iVar);
        this.u.put(i10, cVar2);
        return cVar2;
    }

    @Override // c3.AbstractC1557a
    public final synchronized C5398y i() {
        return this.f9602O;
    }

    @Override // c3.AbstractC1557a
    public final void k() {
        this.f9618y.a();
    }

    @Override // c3.AbstractC1557a
    public final void m(F f6) {
        this.f9589B = f6;
        Looper myLooper = Looper.myLooper();
        J2.i iVar = this.f23387g;
        iVar.getClass();
        O2.i iVar2 = this.f9608l;
        iVar2.b(myLooper, iVar);
        iVar2.a();
        if (this.f9604h) {
            B(false);
            return;
        }
        this.f9619z = this.f9605i.a();
        this.f9588A = new g3.p("DashMediaSource");
        this.f9591D = P.q(null);
        D();
    }

    @Override // c3.AbstractC1557a
    public final void q(InterfaceC1548A interfaceC1548A) {
        c cVar = (c) interfaceC1548A;
        q qVar = cVar.m;
        qVar.f9663i = true;
        qVar.f9658d.removeCallbacksAndMessages(null);
        for (C2858i c2858i : cVar.f9565r) {
            c2858i.B(cVar);
        }
        cVar.f9564q = null;
        this.u.remove(cVar.f9550a);
    }

    @Override // c3.AbstractC1557a
    public final void s() {
        this.f9595H = false;
        this.f9619z = null;
        g3.p pVar = this.f9588A;
        if (pVar != null) {
            pVar.e(null);
            this.f9588A = null;
        }
        C5394u c5394u = i().f58973c;
        synchronized (this) {
            this.f9603P = c5394u;
        }
        this.f9596I = 0L;
        this.f9597J = 0L;
        this.f9592E = this.f9593F;
        this.f9590C = null;
        Handler handler = this.f9591D;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f9591D = null;
        }
        this.f9598K = -9223372036854775807L;
        this.f9599L = 0;
        this.f9600M = -9223372036854775807L;
        this.u.clear();
        V0 v02 = this.n;
        ((HashMap) v02.f1080e).clear();
        ((HashMap) v02.f1077b).clear();
        ((HashMap) v02.f1078c).clear();
        this.f9608l.release();
    }

    @Override // c3.AbstractC1557a
    public final synchronized void w(C5398y c5398y) {
        this.f9602O = c5398y;
        this.f9603P = c5398y.f58973c;
    }

    public final void y() {
        boolean z5;
        g3.p pVar = this.f9588A;
        e eVar = new e(this);
        synchronized (AbstractC3545b.f46135b) {
            z5 = AbstractC3545b.f46136c;
        }
        if (z5) {
            eVar.b();
            return;
        }
        if (pVar == null) {
            pVar = new g3.p("SntpClient");
        }
        pVar.f(new C2960k(25), new h(2, eVar), 1);
    }

    public final void z(s sVar, long j10, long j11) {
        long j12 = sVar.f45189a;
        F2.l lVar = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.m.getClass();
        this.f9611q.c(c1575t, sVar.f45191c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }
}
