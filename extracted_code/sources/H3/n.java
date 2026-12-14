package H3;

import C2.InterfaceC0214g;
import C2.InterfaceC0220m;
import C2.y;
import E6.v;
import c3.C1550C;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final /* synthetic */ class n implements InterfaceC0214g, InterfaceC0220m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6153a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f6154b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6155c;

    public /* synthetic */ n(o oVar, long j10, int i10) {
        this.f6155c = oVar;
        this.f6154b = j10;
        this.f6153a = i10;
    }

    @Override // C2.InterfaceC0214g
    public void accept(Object obj) {
        o oVar = (o) this.f6155c;
        b bVar = (b) obj;
        oVar.f6163h.getClass();
        byte[] u = v.u(bVar.f6127c, bVar.f6125a);
        y yVar = oVar.f6158c;
        yVar.getClass();
        yVar.K(u.length, u);
        oVar.f6156a.c(u.length, yVar);
        long j10 = bVar.f6126b;
        long j11 = this.f6154b;
        if (j10 == -9223372036854775807L) {
            P4.y.x(oVar.f6163h.f21813s == Long.MAX_VALUE);
        } else {
            long j12 = oVar.f6163h.f21813s;
            j11 = j12 == Long.MAX_VALUE ? j11 + j10 : j10 + j12;
        }
        oVar.f6156a.d(j11, this.f6153a | 1, u.length, 0, null);
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        J2.a aVar = (J2.a) this.f6155c;
        J2.g gVar = (J2.g) ((J2.b) obj);
        HashMap hashMap = gVar.f8178h;
        HashMap hashMap2 = gVar.f8179i;
        C1550C c1550c = aVar.f8136d;
        if (c1550c != null) {
            String c2 = gVar.f8173c.c(aVar.f8134b, c1550c);
            Long l10 = (Long) hashMap2.get(c2);
            Long l11 = (Long) hashMap.get(c2);
            hashMap2.put(c2, Long.valueOf((l10 == null ? 0L : l10.longValue()) + this.f6154b));
            hashMap.put(c2, Long.valueOf((l11 != null ? l11.longValue() : 0L) + this.f6153a));
        }
    }

    public /* synthetic */ n(J2.a aVar, int i10, long j10, long j11) {
        this.f6155c = aVar;
        this.f6153a = i10;
        this.f6154b = j10;
    }
}
