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
public final class g implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f18208a;

    /* renamed from: b, reason: collision with root package name */
    public F f18209b;

    /* renamed from: c, reason: collision with root package name */
    public int f18210c;

    /* renamed from: d, reason: collision with root package name */
    public long f18211d = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public int f18212e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f18213f;

    /* renamed from: g, reason: collision with root package name */
    public int f18214g;

    public g(l lVar) {
        this.f18208a = lVar;
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        this.f18211d = j10;
        this.f18213f = j11;
        this.f18214g = 0;
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        F B10 = pVar.B(i10, 2);
        this.f18209b = B10;
        String str = P.f2293a;
        B10.b(this.f18208a.f17375c);
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        int i11;
        int a2;
        this.f18209b.getClass();
        int i12 = this.f18212e;
        if (i12 != -1 && i10 != (a2 = C1032i.a(i12))) {
            String str = P.f2293a;
            Locale locale = Locale.US;
            AbstractC0209b.g("RtpMpeg4Reader", j0.f.e(a2, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
        }
        int a10 = yVar.a();
        this.f18209b.c(a10, yVar);
        if (this.f18214g == 0) {
            byte[] bArr = yVar.f2399a;
            byte[] bArr2 = {0, 0, 1, -74};
            P4.y.s(bArr, "array");
            int i13 = 0;
            loop0: while (true) {
                if (i13 >= bArr.length - 3) {
                    i13 = -1;
                    break;
                }
                for (int i14 = 0; i14 < 4; i14++) {
                    if (bArr[i13 + i14] != bArr2[i14]) {
                        break;
                    }
                }
                break loop0;
                i13++;
            }
            if (i13 != -1) {
                yVar.M(i13 + 4);
                if ((yVar.j() >> 6) == 0) {
                    i11 = 1;
                    this.f18210c = i11;
                }
            }
            i11 = 0;
            this.f18210c = i11;
        }
        this.f18214g += a10;
        if (z5) {
            if (this.f18211d == -9223372036854775807L) {
                this.f18211d = j10;
            }
            this.f18209b.d(kc.d.O(90000, this.f18213f, j10, this.f18211d), this.f18210c, this.f18214g, 0, null);
            this.f18214g = 0;
        }
        this.f18212e = i10;
    }

    @Override // X2.i
    public final void d(long j10) {
    }
}
