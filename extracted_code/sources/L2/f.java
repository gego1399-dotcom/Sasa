package L2;

import C2.P;
import P4.y;
import java.util.List;
import z2.C5377c;
import z2.C5394u;
import z2.C5398y;
import z2.O;
import z2.Q;

/* loaded from: classes3.dex */
public final class f extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final long f9575b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9576c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9577d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9578e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9579f;

    /* renamed from: g, reason: collision with root package name */
    public final long f9580g;

    /* renamed from: h, reason: collision with root package name */
    public final long f9581h;

    /* renamed from: i, reason: collision with root package name */
    public final M2.c f9582i;

    /* renamed from: j, reason: collision with root package name */
    public final C5398y f9583j;

    /* renamed from: k, reason: collision with root package name */
    public final C5394u f9584k;

    public f(long j10, long j11, long j12, int i10, long j13, long j14, long j15, M2.c cVar, C5398y c5398y, C5394u c5394u) {
        y.x(cVar.f10066d == (c5394u != null));
        this.f9575b = j10;
        this.f9576c = j11;
        this.f9577d = j12;
        this.f9578e = i10;
        this.f9579f = j13;
        this.f9580g = j14;
        this.f9581h = j15;
        this.f9582i = cVar;
        this.f9583j = c5398y;
        this.f9584k = c5394u;
    }

    @Override // z2.Q
    public final int b(Object obj) {
        int intValue;
        if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f9578e) >= 0 && intValue < h()) {
            return intValue;
        }
        return -1;
    }

    @Override // z2.Q
    public final O f(int i10, O o3, boolean z5) {
        y.n(i10, h());
        M2.c cVar = this.f9582i;
        String str = z5 ? cVar.b(i10).f10094a : null;
        Integer valueOf = z5 ? Integer.valueOf(this.f9578e + i10) : null;
        long d7 = cVar.d(i10);
        long Q7 = P.Q(cVar.b(i10).f10095b - cVar.b(0).f10095b) - this.f9579f;
        o3.getClass();
        o3.h(str, valueOf, 0, d7, Q7, C5377c.f58872c, false);
        return o3;
    }

    @Override // z2.Q
    public final int h() {
        return this.f9582i.m.size();
    }

    @Override // z2.Q
    public final Object l(int i10) {
        y.n(i10, h());
        return Integer.valueOf(this.f9578e + i10);
    }

    @Override // z2.Q
    public final z2.P m(int i10, z2.P p10, long j10) {
        boolean z5;
        long j11;
        long j12;
        long j13;
        j c2;
        y.n(i10, 1);
        M2.c cVar = this.f9582i;
        boolean z6 = cVar.f10066d;
        long j14 = this.f9581h;
        if (z6 && cVar.f10067e != -9223372036854775807L && cVar.f10064b == -9223372036854775807L) {
            long j15 = 0;
            if (j10 > 0) {
                j14 += j10;
                if (j14 > this.f9580g) {
                    z5 = true;
                    j12 = -9223372036854775807L;
                    j11 = -9223372036854775807L;
                    Object obj = z2.P.f58790q;
                    p10.b(this.f9583j, cVar, this.f9575b, this.f9576c, this.f9577d, true, (cVar.f10066d || cVar.f10067e == j11 || cVar.f10064b != j11) ? false : z5, this.f9584k, j12, this.f9580g, h() - 1, this.f9579f);
                    return p10;
                }
            }
            long j16 = this.f9579f + j14;
            long d7 = cVar.d(0);
            int i11 = 0;
            while (i11 < cVar.m.size() - 1 && j16 >= d7) {
                j16 -= d7;
                i11++;
                d7 = cVar.d(i11);
            }
            M2.h b7 = cVar.b(i11);
            List list = b7.f10096c;
            z5 = true;
            int size = list.size();
            j11 = -9223372036854775807L;
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    j13 = j15;
                    i12 = -1;
                    break;
                }
                j13 = j15;
                if (((M2.a) list.get(i12)).f10054b == 2) {
                    break;
                }
                i12++;
                j15 = j13;
            }
            if (i12 != -1 && (c2 = ((M2.m) ((M2.a) b7.f10096c.get(i12)).f10055c.get(0)).c()) != null && c2.s(d7) != j13) {
                j14 = (c2.a(c2.m(j16, d7)) + j14) - j16;
            }
        } else {
            z5 = true;
            j11 = -9223372036854775807L;
        }
        j12 = j14;
        Object obj2 = z2.P.f58790q;
        p10.b(this.f9583j, cVar, this.f9575b, this.f9576c, this.f9577d, true, (cVar.f10066d || cVar.f10067e == j11 || cVar.f10064b != j11) ? false : z5, this.f9584k, j12, this.f9580g, h() - 1, this.f9579f);
        return p10;
    }

    @Override // z2.Q
    public final int o() {
        return 1;
    }
}
