package X2;

import C2.AbstractC0209b;
import C2.P;
import C2.y;
import Rd.A0;
import W2.C1032i;
import W2.l;
import java.util.Locale;
import k3.F;
import k3.p;

/* loaded from: classes3.dex */
public final class c implements i {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f18168h = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f18169i = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: a, reason: collision with root package name */
    public final l f18170a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f18171b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18172c;

    /* renamed from: d, reason: collision with root package name */
    public F f18173d;

    /* renamed from: e, reason: collision with root package name */
    public long f18174e;

    /* renamed from: f, reason: collision with root package name */
    public long f18175f;

    /* renamed from: g, reason: collision with root package name */
    public int f18176g;

    public c(l lVar) {
        this.f18170a = lVar;
        String str = lVar.f17375c.n;
        str.getClass();
        this.f18171b = "audio/amr-wb".equals(str);
        this.f18172c = lVar.f17374b;
        this.f18174e = -9223372036854775807L;
        this.f18176g = -1;
        this.f18175f = 0L;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18174e = j10;
        this.f18175f = j11;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 1);
        this.f18173d = B10;
        B10.b(this.f18170a.f17375c);
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        int a2;
        this.f18173d.getClass();
        int i11 = this.f18176g;
        if (i11 != -1 && i10 != (a2 = C1032i.a(i11))) {
            String str = P.f2293a;
            Locale locale = Locale.US;
            AbstractC0209b.g("RtpAmrReader", j0.f.e(a2, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", "."));
        }
        yVar.N(1);
        int j11 = (yVar.j() >> 3) & 15;
        boolean z6 = (j11 >= 0 && j11 <= 8) || j11 == 15;
        boolean z10 = this.f18171b;
        String str2 = z10 ? "WB" : "NB";
        if (!z6) {
            throw new IllegalArgumentException(A0.C("Illegal AMR %s frame type %s", str2, Integer.valueOf(j11)));
        }
        int i12 = z10 ? f18169i[j11] : f18168h[j11];
        int a10 = yVar.a();
        P4.y.j("compound payload not supported currently", a10 == i12);
        this.f18173d.c(a10, yVar);
        this.f18173d.d(kc.d.O(this.f18172c, this.f18175f, j10, this.f18174e), 1, a10, 0, null);
        this.f18176g = i10;
    }

    @Override // X2.i
    public final void d(long j10) {
        this.f18174e = j10;
    }
}
