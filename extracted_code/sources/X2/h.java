package X2;

import A.B;
import C2.AbstractC0209b;
import C2.P;
import C2.y;
import W2.C1032i;
import W2.l;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import k3.AbstractC4011b;
import k3.F;
import k3.p;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f18215a;

    /* renamed from: b, reason: collision with root package name */
    public F f18216b;

    /* renamed from: d, reason: collision with root package name */
    public long f18218d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f18220f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f18221g;

    /* renamed from: c, reason: collision with root package name */
    public long f18217c = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f18219e = -1;

    public h(l lVar) {
        this.f18215a = lVar;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18217c = j10;
        this.f18218d = j11;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 1);
        this.f18216b = B10;
        B10.b(this.f18215a.f17375c);
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        this.f18216b.getClass();
        if (!this.f18220f) {
            int i11 = yVar.f2400b;
            P4.y.j("ID Header has insufficient data", yVar.f2401c > 18);
            P4.y.j("ID Header missing", yVar.x(8, StandardCharsets.UTF_8).equals("OpusHead"));
            P4.y.j("version number must always be 1", yVar.z() == 1);
            yVar.M(i11);
            ArrayList a2 = AbstractC4011b.a(yVar.f2399a);
            C5387m a10 = this.f18215a.f17375c.a();
            a10.f58928p = a2;
            B.A(a10, this.f18216b);
            this.f18220f = true;
        } else if (this.f18221g) {
            int a11 = C1032i.a(this.f18219e);
            if (i10 != a11) {
                String str = P.f2293a;
                Locale locale = Locale.US;
                AbstractC0209b.g("RtpOpusReader", j0.f.e(a11, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", "."));
            }
            int a12 = yVar.a();
            this.f18216b.c(a12, yVar);
            this.f18216b.d(kc.d.O(48000, this.f18218d, j10, this.f18217c), 1, a12, 0, null);
        } else {
            P4.y.j("Comment Header has insufficient data", yVar.f2401c >= 8);
            P4.y.j("Comment Header should follow ID Header", yVar.x(8, StandardCharsets.UTF_8).equals("OpusTags"));
            this.f18221g = true;
        }
        this.f18219e = i10;
    }

    @Override // X2.i
    public final void d(long j10) {
        this.f18217c = j10;
    }
}
