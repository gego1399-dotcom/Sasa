package X2;

import C2.AbstractC0209b;
import C2.P;
import C2.y;
import W2.C1032i;
import W2.l;
import java.util.Locale;
import k3.F;
import k3.p;

/* loaded from: classes3.dex */
public final class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f18222a;

    /* renamed from: b, reason: collision with root package name */
    public F f18223b;

    /* renamed from: c, reason: collision with root package name */
    public long f18224c = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public long f18225d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f18226e = -1;

    public j(l lVar) {
        this.f18222a = lVar;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18224c = j10;
        this.f18225d = j11;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 1);
        this.f18223b = B10;
        B10.b(this.f18222a.f17375c);
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        int a2;
        this.f18223b.getClass();
        int i11 = this.f18226e;
        if (i11 != -1 && i10 != (a2 = C1032i.a(i11))) {
            String str = P.f2293a;
            Locale locale = Locale.US;
            AbstractC0209b.g("RtpPcmReader", j0.f.e(a2, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", "."));
        }
        long O6 = kc.d.O(this.f18222a.f17374b, this.f18225d, j10, this.f18224c);
        int a10 = yVar.a();
        this.f18223b.c(a10, yVar);
        this.f18223b.d(O6, 1, a10, 0, null);
        this.f18226e = i10;
    }

    @Override // X2.i
    public final void d(long j10) {
        this.f18224c = j10;
    }
}
