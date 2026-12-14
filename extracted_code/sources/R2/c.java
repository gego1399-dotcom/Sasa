package R2;

import C2.P;
import Fi.N;
import K2.D;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import c3.C1575t;
import hd.q0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import z2.C5387m;
import z2.E;
import z2.F;

/* loaded from: classes3.dex */
public final class c implements g3.i {

    /* renamed from: o, reason: collision with root package name */
    public static final D f13246o = new D(15);

    /* renamed from: a, reason: collision with root package name */
    public final N f13247a;

    /* renamed from: b, reason: collision with root package name */
    public final s f13248b;

    /* renamed from: c, reason: collision with root package name */
    public final x5.f f13249c;

    /* renamed from: f, reason: collision with root package name */
    public O2.e f13252f;

    /* renamed from: g, reason: collision with root package name */
    public g3.p f13253g;

    /* renamed from: h, reason: collision with root package name */
    public Handler f13254h;

    /* renamed from: i, reason: collision with root package name */
    public P2.l f13255i;

    /* renamed from: j, reason: collision with root package name */
    public o f13256j;

    /* renamed from: k, reason: collision with root package name */
    public Uri f13257k;

    /* renamed from: l, reason: collision with root package name */
    public l f13258l;
    public boolean m;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f13251e = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f13250d = new HashMap();
    public long n = -9223372036854775807L;

    public c(N n, x5.f fVar, s sVar) {
        this.f13247a = n;
        this.f13248b = sVar;
        this.f13249c = fVar;
    }

    public final l a(boolean z5, Uri uri) {
        HashMap hashMap = this.f13250d;
        l lVar = ((b) hashMap.get(uri)).f13237d;
        if (lVar != null && z5) {
            if (!uri.equals(this.f13257k)) {
                List list = this.f13256j.f13348e;
                int i10 = 0;
                while (true) {
                    if (i10 >= list.size()) {
                        break;
                    }
                    if (uri.equals(((n) list.get(i10)).f13340a)) {
                        l lVar2 = this.f13258l;
                        if (lVar2 == null || !lVar2.f13329o) {
                            this.f13257k = uri;
                            b bVar = (b) hashMap.get(uri);
                            l lVar3 = bVar.f13237d;
                            if (lVar3 == null || !lVar3.f13329o) {
                                bVar.f(b(uri));
                            } else {
                                this.f13258l = lVar3;
                                this.f13255i.y(lVar3);
                            }
                        }
                    } else {
                        i10++;
                    }
                }
            }
            b bVar2 = (b) hashMap.get(uri);
            l lVar4 = bVar2.f13237d;
            if (!bVar2.f13244k) {
                bVar2.f13244k = true;
                if (lVar4 != null && !lVar4.f13329o) {
                    bVar2.c(true);
                }
            }
        }
        return lVar;
    }

    public final Uri b(Uri uri) {
        h hVar;
        l lVar = this.f13258l;
        if (lVar == null || !lVar.f13335v.f13319e || (hVar = (h) ((q0) lVar.f13334t).get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(hVar.f13301b));
        int i10 = hVar.f13302c;
        if (i10 != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i10));
        }
        return buildUpon.build();
    }

    public final boolean c(Uri uri) {
        int i10;
        b bVar = (b) this.f13250d.get(uri);
        if (bVar.f13237d == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, P.e0(bVar.f13237d.u));
        l lVar = bVar.f13237d;
        return lVar.f13329o || (i10 = lVar.f13320d) == 2 || i10 == 1 || bVar.f13238e + max > elapsedRealtime;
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
            F2.D d7 = sVar.f45192d;
            c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        }
        this.f13252f.h(c1575t, sVar.f45191c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i10);
    }

    @Override // g3.i
    public final g3.j o(g3.l lVar, long j10, long j11, IOException iOException, int i10) {
        long min;
        g3.s sVar = (g3.s) lVar;
        long j12 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        F2.D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        int i11 = sVar.f45191c;
        this.f13249c.getClass();
        Throwable th2 = iOException;
        while (true) {
            if (th2 == null) {
                min = Math.min((i10 - 1) * 1000, 5000);
                break;
            }
            if ((th2 instanceof F) || (th2 instanceof FileNotFoundException) || (th2 instanceof F2.v) || (th2 instanceof g3.o) || ((th2 instanceof F2.i) && ((F2.i) th2).f4826a == 2008)) {
                break;
            }
            th2 = th2.getCause();
        }
        min = -9223372036854775807L;
        boolean z5 = min == -9223372036854775807L;
        this.f13252f.g(c1575t, i11, iOException, z5);
        return z5 ? g3.p.f45185f : new g3.j(0, min);
    }

    @Override // g3.i
    public final void p(g3.l lVar, long j10, long j11, boolean z5) {
        g3.s sVar = (g3.s) lVar;
        long j12 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        F2.D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.f13249c.getClass();
        this.f13252f.c(c1575t, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // g3.i
    public final void t(g3.l lVar, long j10, long j11) {
        o oVar;
        g3.s sVar = (g3.s) lVar;
        p pVar = (p) sVar.f45194f;
        boolean z5 = pVar instanceof l;
        if (z5) {
            String str = pVar.f13355a;
            o oVar2 = o.f13346l;
            Uri parse = Uri.parse(str);
            C5387m c5387m = new C5387m();
            c5387m.f58915a = "0";
            c5387m.f58926l = E.p("application/x-mpegURL");
            List singletonList = Collections.singletonList(new n(parse, new androidx.media3.common.b(c5387m), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            oVar = new o("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            oVar = (o) pVar;
        }
        this.f13256j = oVar;
        this.f13257k = ((n) oVar.f13348e.get(0)).f13340a;
        this.f13251e.add(new a(this));
        List list2 = oVar.f13347d;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            Uri uri = (Uri) list2.get(i10);
            this.f13250d.put(uri, new b(this, uri));
        }
        F2.l lVar2 = sVar.f45190b;
        F2.D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        b bVar = (b) this.f13250d.get(this.f13257k);
        if (z5) {
            bVar.g((l) pVar, c1575t);
        } else {
            bVar.c(false);
        }
        this.f13249c.getClass();
        this.f13252f.d(c1575t, 4);
    }
}
