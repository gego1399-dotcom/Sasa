package X2;

import A.B;
import C2.AbstractC0209b;
import C2.P;
import C2.y;
import W2.C1032i;
import W2.l;
import java.util.Locale;
import k3.F;
import k3.p;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class k implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f18227a;

    /* renamed from: b, reason: collision with root package name */
    public F f18228b;

    /* renamed from: c, reason: collision with root package name */
    public long f18229c = -9223372036854775807L;

    /* renamed from: d, reason: collision with root package name */
    public int f18230d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f18231e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f18232f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f18233g = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f18234h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f18235i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f18236j;

    public k(l lVar) {
        this.f18227a = lVar;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18229c = j10;
        this.f18231e = -1;
        this.f18233g = j11;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 2);
        this.f18228b = B10;
        B10.b(this.f18227a.f17375c);
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        this.f18228b.getClass();
        int z6 = yVar.z();
        if ((z6 & 16) == 16 && (z6 & 7) == 0) {
            if (this.f18234h && this.f18231e > 0) {
                F f6 = this.f18228b;
                f6.getClass();
                f6.d(this.f18232f, this.f18235i ? 1 : 0, this.f18231e, 0, null);
                this.f18231e = -1;
                this.f18232f = -9223372036854775807L;
                this.f18234h = false;
            }
            this.f18234h = true;
        } else {
            if (!this.f18234h) {
                AbstractC0209b.g("RtpVP8Reader", "RTP packet is not the start of a new VP8 partition, skipping.");
                return;
            }
            int a2 = C1032i.a(this.f18230d);
            if (i10 < a2) {
                String str = P.f2293a;
                Locale locale = Locale.US;
                AbstractC0209b.g("RtpVP8Reader", j0.f.e(a2, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                return;
            }
        }
        if ((z6 & 128) != 0) {
            int z10 = yVar.z();
            if ((z10 & 128) != 0 && (yVar.z() & 128) != 0) {
                yVar.N(1);
            }
            if ((z10 & 64) != 0) {
                yVar.N(1);
            }
            if ((z10 & 32) != 0 || (z10 & 16) != 0) {
                yVar.N(1);
            }
        }
        if (this.f18231e == -1 && this.f18234h) {
            this.f18235i = (yVar.j() & 1) == 0;
        }
        if (!this.f18236j) {
            int i11 = yVar.f2400b;
            yVar.M(i11 + 6);
            int s6 = yVar.s() & 16383;
            int s10 = yVar.s() & 16383;
            yVar.M(i11);
            androidx.media3.common.b bVar = this.f18227a.f17375c;
            if (s6 != bVar.u || s10 != bVar.f21815v) {
                F f10 = this.f18228b;
                C5387m a10 = bVar.a();
                a10.f58932t = s6;
                a10.u = s10;
                B.A(a10, f10);
            }
            this.f18236j = true;
        }
        int a11 = yVar.a();
        this.f18228b.c(a11, yVar);
        int i12 = this.f18231e;
        if (i12 == -1) {
            this.f18231e = a11;
        } else {
            this.f18231e = i12 + a11;
        }
        this.f18232f = kc.d.O(90000, this.f18233g, j10, this.f18229c);
        if (z5) {
            F f11 = this.f18228b;
            f11.getClass();
            f11.d(this.f18232f, this.f18235i ? 1 : 0, this.f18231e, 0, null);
            this.f18231e = -1;
            this.f18232f = -9223372036854775807L;
            this.f18234h = false;
        }
        this.f18230d = i10;
    }

    @Override // X2.i
    public final void d(long j10) {
        P4.y.x(this.f18229c == -9223372036854775807L);
        this.f18229c = j10;
    }
}
