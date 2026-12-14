package R2;

import C2.P;
import F2.D;
import F2.InterfaceC0374g;
import F2.InterfaceC0375h;
import P4.y;
import android.net.Uri;
import android.os.SystemClock;
import c3.C1575t;
import hd.AbstractC3588u;
import hd.J;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import z2.F;

/* loaded from: classes3.dex */
public final class b implements g3.i {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f13234a;

    /* renamed from: b, reason: collision with root package name */
    public final g3.p f13235b = new g3.p("DefaultHlsPlaylistTracker:MediaPlaylist");

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0375h f13236c;

    /* renamed from: d, reason: collision with root package name */
    public l f13237d;

    /* renamed from: e, reason: collision with root package name */
    public long f13238e;

    /* renamed from: f, reason: collision with root package name */
    public long f13239f;

    /* renamed from: g, reason: collision with root package name */
    public long f13240g;

    /* renamed from: h, reason: collision with root package name */
    public long f13241h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13242i;

    /* renamed from: j, reason: collision with root package name */
    public IOException f13243j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13244k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c f13245l;

    public b(c cVar, Uri uri) {
        this.f13245l = cVar;
        this.f13234a = uri;
        this.f13236c = ((InterfaceC0374g) cVar.f13247a.f5207b).a();
    }

    public static boolean a(b bVar, long j10) {
        bVar.f13241h = SystemClock.elapsedRealtime() + j10;
        Uri uri = bVar.f13234a;
        c cVar = bVar.f13245l;
        if (!uri.equals(cVar.f13257k)) {
            return true;
        }
        List list = cVar.f13256j.f13348e;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = (b) cVar.f13250d.get(((n) list.get(i10)).f13340a);
            bVar2.getClass();
            if (elapsedRealtime > bVar2.f13241h) {
                Uri uri2 = bVar2.f13234a;
                cVar.f13257k = uri2;
                bVar2.f(cVar.b(uri2));
                return true;
            }
        }
        return false;
    }

    public final Uri b() {
        l lVar = this.f13237d;
        Uri uri = this.f13234a;
        if (lVar != null) {
            k kVar = lVar.f13335v;
            if (kVar.f13315a != -9223372036854775807L || kVar.f13319e) {
                Uri.Builder buildUpon = uri.buildUpon();
                l lVar2 = this.f13237d;
                if (lVar2.f13335v.f13319e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(lVar2.f13327k + lVar2.f13332r.size()));
                    l lVar3 = this.f13237d;
                    if (lVar3.n != -9223372036854775807L) {
                        J j10 = lVar3.f13333s;
                        int size = j10.size();
                        if (!j10.isEmpty() && ((g) AbstractC3588u.i(j10)).m) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                k kVar2 = this.f13237d.f13335v;
                if (kVar2.f13315a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", kVar2.f13316b ? com.huawei.hms.feature.dynamic.b.f34007t : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void c(boolean z5) {
        f(z5 ? b() : this.f13234a);
    }

    public final void d(Uri uri) {
        c cVar = this.f13245l;
        g3.r w02 = cVar.f13248b.w0(cVar.f13256j, this.f13237d);
        Map map = Collections.EMPTY_MAP;
        y.s(uri, "The uri must be set.");
        g3.s sVar = new g3.s(this.f13236c, new F2.l(uri, 0L, 1, null, map, 0L, -1L, null, 1), 4, w02);
        this.f13235b.f(sVar, this, cVar.f13249c.h(sVar.f45191c));
    }

    @Override // g3.i
    public final void e(g3.l lVar, long j10, long j11, int i10) {
        C1575t c1575t;
        g3.s sVar = (g3.s) lVar;
        if (i10 == 0) {
            long j12 = sVar.f45189a;
            c1575t = new C1575t(j10, sVar.f45190b);
        } else {
            long j13 = sVar.f45189a;
            F2.l lVar2 = sVar.f45190b;
            D d7 = sVar.f45192d;
            c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        }
        this.f13245l.f13252f.h(c1575t, sVar.f45191c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i10);
    }

    public final void f(Uri uri) {
        this.f13241h = 0L;
        if (this.f13242i) {
            return;
        }
        g3.p pVar = this.f13235b;
        if (pVar.d() || pVar.c()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = this.f13240g;
        if (elapsedRealtime >= j10) {
            d(uri);
        } else {
            this.f13242i = true;
            this.f13245l.f13254h.postDelayed(new Aa.c(27, this, uri), j10 - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(R2.l r73, c3.C1575t r74) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R2.b.g(R2.l, c3.t):void");
    }

    @Override // g3.i
    public final g3.j o(g3.l lVar, long j10, long j11, IOException iOException, int i10) {
        g3.s sVar = (g3.s) lVar;
        long j12 = sVar.f45189a;
        int i11 = sVar.f45191c;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        Uri uri = d7.f4793c;
        C1575t c1575t = new C1575t(lVar2, uri, d7.f4794d, j10, j11, d7.f4792b);
        boolean z5 = uri.getQueryParameter("_HLS_msn") != null;
        boolean z6 = iOException instanceof q;
        g3.j jVar = g3.p.f45184e;
        c cVar = this.f13245l;
        if (z5 || z6) {
            int i12 = iOException instanceof F2.y ? ((F2.y) iOException).f4887c : Integer.MAX_VALUE;
            if (z6 || i12 == 400 || i12 == 503) {
                this.f13240g = SystemClock.elapsedRealtime();
                c(false);
                O2.e eVar = cVar.f13252f;
                String str = P.f2293a;
                eVar.g(c1575t, i11, iOException, true);
                return jVar;
            }
        }
        C3.h hVar = new C3.h(i10, 9, iOException);
        Iterator it = cVar.f13251e.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= !((t) it.next()).e(this.f13234a, hVar, false);
        }
        x5.f fVar = cVar.f13249c;
        if (z10) {
            fVar.getClass();
            long i13 = x5.f.i(hVar);
            jVar = i13 != -9223372036854775807L ? new g3.j(0, i13) : g3.p.f45185f;
        }
        boolean a2 = jVar.a();
        cVar.f13252f.g(c1575t, i11, iOException, !a2);
        if (!a2) {
            fVar.getClass();
        }
        return jVar;
    }

    @Override // g3.i
    public final void p(g3.l lVar, long j10, long j11, boolean z5) {
        g3.s sVar = (g3.s) lVar;
        long j12 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        c cVar = this.f13245l;
        cVar.f13249c.getClass();
        cVar.f13252f.c(c1575t, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // g3.i
    public final void t(g3.l lVar, long j10, long j11) {
        g3.s sVar = (g3.s) lVar;
        p pVar = (p) sVar.f45194f;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        if (pVar instanceof l) {
            g((l) pVar, c1575t);
            this.f13245l.f13252f.d(c1575t, 4);
        } else {
            F b7 = F.b("Loaded playlist has unexpected type.", null);
            this.f13243j = b7;
            this.f13245l.f13252f.g(c1575t, 4, b7, true);
        }
        this.f13245l.f13249c.getClass();
    }
}
