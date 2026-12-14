package L2;

import C2.AbstractC0209b;
import C2.P;
import F2.D;
import F2.v;
import M2.u;
import android.net.Uri;
import c3.C1575t;
import com.google.android.gms.internal.auth.AbstractC2093y;
import g3.s;
import h3.AbstractC3545b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;
import z2.F;

/* loaded from: classes3.dex */
public final class e implements g3.i, g3.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f9574a;

    @Override // g3.q
    public void a() {
        i iVar = this.f9574a;
        iVar.f9588A.a();
        IOException iOException = iVar.f9590C;
        if (iOException != null) {
            throw iOException;
        }
    }

    public void b() {
        long j10;
        i iVar = this.f9574a;
        synchronized (AbstractC3545b.f46135b) {
            try {
                j10 = AbstractC3545b.f46136c ? AbstractC3545b.f46137d : -9223372036854775807L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        iVar.f9598K = j10;
        iVar.B(true);
    }

    @Override // g3.i
    public void e(g3.l lVar, long j10, long j11, int i10) {
        C1575t c1575t;
        s sVar = (s) lVar;
        if (i10 == 0) {
            long j12 = sVar.f45189a;
            c1575t = new C1575t(j10, sVar.f45190b);
        } else {
            long j13 = sVar.f45189a;
            F2.l lVar2 = sVar.f45190b;
            D d7 = sVar.f45192d;
            c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        }
        this.f9574a.f9611q.h(c1575t, sVar.f45191c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i10);
    }

    @Override // g3.i
    public g3.j o(g3.l lVar, long j10, long j11, IOException iOException, int i10) {
        long min;
        s sVar = (s) lVar;
        long j12 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        int i11 = sVar.f45191c;
        i iVar = this.f9574a;
        iVar.m.getClass();
        for (Throwable th2 = iOException; th2 != null; th2 = th2.getCause()) {
            if ((th2 instanceof F) || (th2 instanceof FileNotFoundException) || (th2 instanceof v) || (th2 instanceof g3.o) || ((th2 instanceof F2.i) && ((F2.i) th2).f4826a == 2008)) {
                min = -9223372036854775807L;
                break;
            }
        }
        min = Math.min((i10 - 1) * 1000, 5000);
        g3.j jVar = min == -9223372036854775807L ? g3.p.f45185f : new g3.j(0, min);
        iVar.f9611q.g(c1575t, i11, iOException, !jVar.a());
        return jVar;
    }

    @Override // g3.i
    public void p(g3.l lVar, long j10, long j11, boolean z5) {
        this.f9574a.z((s) lVar, j10, j11);
    }

    @Override // g3.i
    public void t(g3.l lVar, long j10, long j11) {
        long j12;
        s sVar = (s) lVar;
        i iVar = this.f9574a;
        long j13 = sVar.f45189a;
        F2.l lVar2 = sVar.f45190b;
        D d7 = sVar.f45192d;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        iVar.m.getClass();
        iVar.f9611q.d(c1575t, sVar.f45191c);
        M2.c cVar = (M2.c) sVar.f45194f;
        M2.c cVar2 = iVar.f9594G;
        int size = cVar2 == null ? 0 : cVar2.m.size();
        long j14 = cVar.b(0).f10095b;
        int i10 = 0;
        while (i10 < size && iVar.f9594G.b(i10).f10095b < j14) {
            i10++;
        }
        if (cVar.f10066d) {
            if (size - i10 > cVar.m.size()) {
                AbstractC0209b.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j15 = iVar.f9600M;
                j12 = -9223372036854775807L;
                if (j15 == -9223372036854775807L || cVar.f10070h * 1000 > j15) {
                    iVar.f9599L = 0;
                } else {
                    AbstractC0209b.g("DashMediaSource", "Loaded stale dynamic manifest: " + cVar.f10070h + ", " + iVar.f9600M);
                }
            }
            int i11 = iVar.f9599L;
            iVar.f9599L = i11 + 1;
            if (i11 < iVar.m.h(sVar.f45191c)) {
                iVar.f9591D.postDelayed(iVar.f9615v, Math.min((iVar.f9599L - 1) * 1000, 5000));
                return;
            } else {
                iVar.f9590C = new a();
                return;
            }
        }
        j12 = -9223372036854775807L;
        iVar.f9594G = cVar;
        iVar.f9595H = cVar.f10066d & iVar.f9595H;
        iVar.f9596I = j10 - j11;
        iVar.f9597J = j10;
        iVar.f9601N += i10;
        synchronized (iVar.f9614t) {
            if (sVar.f45190b.f4842a.equals(iVar.f9592E)) {
                Uri uri = iVar.f9594G.f10073k;
                if (uri == null) {
                    uri = AbstractC2093y.F(sVar.f45192d.f4793c);
                }
                iVar.f9592E = uri;
            }
        }
        M2.c cVar3 = iVar.f9594G;
        if (!cVar3.f10066d || iVar.f9598K != j12) {
            iVar.B(true);
            return;
        }
        u uVar = cVar3.f10071i;
        if (uVar == null) {
            iVar.y();
            return;
        }
        String str = uVar.f10138b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                iVar.f9598K = P.T(uVar.f10139c) - iVar.f9597J;
                iVar.B(true);
                return;
            } catch (F e10) {
                iVar.A(e10);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            iVar.C(uVar, new g());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            iVar.C(uVar, new E6.v(26));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            iVar.y();
        } else {
            iVar.A(new IOException("Unsupported UTC timing scheme"));
        }
    }
}
