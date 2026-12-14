package androidx.media3.exoplayer.offline;

import C2.P;
import G2.e;
import V2.p;
import V2.t;
import V2.x;
import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.exoplayer.offline.DownloadRequest;
import b3.C1463a;
import hd.F;
import hd.J;
import hd.l0;
import j0.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import z2.C5373B;
import z2.C5391q;
import z2.C5392s;
import z2.C5393t;
import z2.C5394u;
import z2.C5395v;
import z2.C5396w;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final e f21854a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f21855b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f21856c = new SparseArray();

    public a(e eVar, Executor executor) {
        this.f21854a = eVar;
        this.f21855b = executor;
    }

    public static x b(Class cls, e eVar) {
        try {
            return (x) cls.getConstructor(e.class).newInstance(eVar);
        } catch (Exception e10) {
            throw new IllegalStateException("Downloader factory missing", e10);
        }
    }

    public final p a(DownloadRequest downloadRequest) {
        x c2;
        Uri uri = downloadRequest.f21842b;
        int J10 = P.J(uri, downloadRequest.f21843c);
        Executor executor = this.f21855b;
        e eVar = this.f21854a;
        if (J10 != 0 && J10 != 1 && J10 != 2) {
            if (J10 != 4) {
                throw new IllegalArgumentException(f.f(J10, "Unsupported type: "));
            }
            DownloadRequest.ByteRange byteRange = downloadRequest.f21848h;
            C5391q c5391q = new C5391q();
            F f6 = J.f46228b;
            l0 l0Var = l0.f46302e;
            List list = Collections.EMPTY_LIST;
            l0 l0Var2 = l0.f46302e;
            C5393t c5393t = new C5393t();
            return new t(new C5398y("", new C5392s(c5391q), uri != null ? new C5395v(uri, null, null, list, downloadRequest.f21846f, l0Var2, -9223372036854775807L) : null, new C5394u(c5393t), C5373B.f58735B, C5396w.f58970a), eVar, executor, byteRange != null ? byteRange.f21850a : 0L, byteRange != null ? byteRange.f21851b : -1L);
        }
        SparseArray sparseArray = this.f21856c;
        if (P.l(J10, sparseArray)) {
            c2 = (x) sparseArray.get(J10);
        } else {
            try {
                c2 = c(J10, eVar);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException(f.f(J10, "Module missing for content type "), e10);
            }
        }
        x xVar = c2;
        C5391q c5391q2 = new C5391q();
        F f10 = J.f46228b;
        l0 l0Var3 = l0.f46302e;
        List list2 = Collections.EMPTY_LIST;
        l0 l0Var4 = l0.f46302e;
        C5393t c5393t2 = new C5393t();
        C5396w c5396w = C5396w.f58970a;
        DownloadRequest.TimeRange timeRange = downloadRequest.f21849i;
        List list3 = downloadRequest.f21844d;
        if (list3 != null && !list3.isEmpty()) {
            list2 = Collections.unmodifiableList(new ArrayList(list3));
        }
        C5398y c5398y = new C5398y("", new C5392s(c5391q2), uri != null ? new C5395v(uri, null, null, list2, downloadRequest.f21846f, l0Var4, -9223372036854775807L) : null, new C5394u(c5393t2), C5373B.f58735B, c5396w);
        if (timeRange != null) {
            xVar.d(timeRange.f21852a).b(timeRange.f21853b);
        }
        return xVar.c(executor).a(c5398y);
    }

    public final x c(int i10, e eVar) {
        x b7;
        if (i10 == 0) {
            b7 = b(N2.c.class.asSubclass(x.class), eVar);
        } else if (i10 == 1) {
            b7 = b(C1463a.class.asSubclass(x.class), eVar);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(f.f(i10, "Unsupported type: "));
            }
            b7 = b(Q2.a.class.asSubclass(x.class), eVar);
        }
        this.f21856c.put(i10, b7);
        return b7;
    }
}
