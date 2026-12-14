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
public final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18177a;

    /* renamed from: b, reason: collision with root package name */
    public final l f18178b;

    /* renamed from: c, reason: collision with root package name */
    public F f18179c;

    /* renamed from: d, reason: collision with root package name */
    public long f18180d;

    /* renamed from: e, reason: collision with root package name */
    public long f18181e;

    /* renamed from: f, reason: collision with root package name */
    public int f18182f;

    /* renamed from: g, reason: collision with root package name */
    public int f18183g;

    /* renamed from: h, reason: collision with root package name */
    public long f18184h;

    /* renamed from: i, reason: collision with root package name */
    public int f18185i;

    /* renamed from: j, reason: collision with root package name */
    public int f18186j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f18187k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f18188l;
    public boolean m;

    public d(l lVar, int i10) {
        this.f18177a = i10;
        switch (i10) {
            case 1:
                this.f18178b = lVar;
                this.f18180d = -9223372036854775807L;
                this.f18183g = -1;
                this.f18184h = -9223372036854775807L;
                this.f18181e = 0L;
                this.f18182f = -1;
                this.f18185i = -1;
                this.f18186j = -1;
                break;
            default:
                this.f18178b = lVar;
                this.f18180d = -9223372036854775807L;
                this.f18183g = -1;
                break;
        }
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        switch (this.f18177a) {
            case 0:
                this.f18180d = j10;
                this.f18182f = 0;
                this.f18181e = j11;
                break;
            default:
                this.f18180d = j10;
                this.f18183g = -1;
                this.f18181e = j11;
                break;
        }
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        switch (this.f18177a) {
            case 0:
                F B10 = pVar.B(i10, 2);
                this.f18179c = B10;
                B10.b(this.f18178b.f17375c);
                break;
            default:
                F B11 = pVar.B(i10, 2);
                this.f18179c = B11;
                B11.b(this.f18178b.f17375c);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        int i11;
        int i12;
        int i13 = this.f18177a;
        l lVar = this.f18178b;
        switch (i13) {
            case 0:
                this.f18179c.getClass();
                int i14 = yVar.f2400b;
                int G5 = yVar.G();
                Object[] objArr = (G5 & 1024) > 0;
                if ((G5 & 512) != 0 || (G5 & 504) != 0 || (G5 & 7) != 0) {
                    AbstractC0209b.g("RtpH263Reader", "Dropping packet: video reduncancy coding is not supported, packet header VRC, or PLEN or PEBIT is non-zero");
                    break;
                } else {
                    if (objArr == true) {
                        if (this.m && this.f18182f > 0) {
                            F f6 = this.f18179c;
                            f6.getClass();
                            f6.d(this.f18184h, this.f18187k ? 1 : 0, this.f18182f, 0, null);
                            this.f18182f = 0;
                            this.f18184h = -9223372036854775807L;
                            this.f18187k = false;
                            this.m = false;
                        }
                        this.m = true;
                        if ((yVar.j() & 252) < 128) {
                            AbstractC0209b.g("RtpH263Reader", "Picture start Code (PSC) missing, dropping packet.");
                            break;
                        } else {
                            byte[] bArr = yVar.f2399a;
                            bArr[i14] = 0;
                            bArr[i14 + 1] = 0;
                            yVar.M(i14);
                        }
                    } else if (this.m) {
                        int a2 = C1032i.a(this.f18183g);
                        if (i10 < a2) {
                            String str = P.f2293a;
                            Locale locale = Locale.US;
                            AbstractC0209b.g("RtpH263Reader", j0.f.e(a2, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                            break;
                        }
                    } else {
                        AbstractC0209b.g("RtpH263Reader", "First payload octet of the H263 packet is not the beginning of a new H263 partition, Dropping current packet.");
                        break;
                    }
                    if (this.f18182f == 0) {
                        boolean z6 = this.f18188l;
                        int i15 = yVar.f2400b;
                        if (((yVar.B() >> 10) & 63) == 32) {
                            int j11 = yVar.j();
                            int i16 = (j11 >> 1) & 1;
                            if (!z6 && i16 == 0) {
                                int i17 = (j11 >> 2) & 7;
                                if (i17 == 1) {
                                    this.f18185i = 128;
                                    this.f18186j = 96;
                                } else {
                                    int i18 = i17 - 2;
                                    this.f18185i = 176 << i18;
                                    this.f18186j = 144 << i18;
                                }
                            }
                            yVar.M(i15);
                            this.f18187k = i16 == 0;
                        } else {
                            yVar.M(i15);
                            this.f18187k = false;
                        }
                        if (!this.f18188l && this.f18187k) {
                            int i19 = this.f18185i;
                            androidx.media3.common.b bVar = lVar.f17375c;
                            if (i19 != bVar.u || this.f18186j != bVar.f21815v) {
                                F f10 = this.f18179c;
                                C5387m a10 = bVar.a();
                                a10.f58932t = this.f18185i;
                                a10.u = this.f18186j;
                                B.A(a10, f10);
                            }
                            this.f18188l = true;
                        }
                    }
                    int a11 = yVar.a();
                    this.f18179c.c(a11, yVar);
                    this.f18182f += a11;
                    this.f18184h = kc.d.O(90000, this.f18181e, j10, this.f18180d);
                    if (z5) {
                        F f11 = this.f18179c;
                        f11.getClass();
                        f11.d(this.f18184h, this.f18187k ? 1 : 0, this.f18182f, 0, null);
                        this.f18182f = 0;
                        this.f18184h = -9223372036854775807L;
                        this.f18187k = false;
                        this.m = false;
                    }
                    this.f18183g = i10;
                    break;
                }
                break;
            default:
                this.f18179c.getClass();
                int z10 = yVar.z();
                if ((z10 & 8) == 8) {
                    if (this.f18187k && this.f18183g > 0) {
                        F f12 = this.f18179c;
                        f12.getClass();
                        f12.d(this.f18184h, this.m ? 1 : 0, this.f18183g, 0, null);
                        this.f18183g = -1;
                        this.f18184h = -9223372036854775807L;
                        this.f18187k = false;
                    }
                    this.f18187k = true;
                } else if (this.f18187k) {
                    int a12 = C1032i.a(this.f18182f);
                    if (i10 < a12) {
                        String str2 = P.f2293a;
                        Locale locale2 = Locale.US;
                        AbstractC0209b.g("RtpVp9Reader", j0.f.e(a12, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                        break;
                    }
                } else {
                    AbstractC0209b.g("RtpVp9Reader", "First payload octet of the RTP packet is not the beginning of a new VP9 partition, Dropping current packet.");
                    break;
                }
                if ((z10 & 128) == 0 || (yVar.z() & 128) == 0 || yVar.a() >= 1) {
                    int i20 = z10 & 16;
                    P4.y.j("VP9 flexible mode is not supported.", i20 == 0);
                    if ((z10 & 32) != 0) {
                        yVar.N(1);
                        if (yVar.a() >= 1) {
                            if (i20 == 0) {
                                yVar.N(1);
                            }
                        }
                    }
                    if ((z10 & 2) != 0) {
                        int z11 = yVar.z();
                        int i21 = (z11 >> 5) & 7;
                        if ((z11 & 16) != 0) {
                            int i22 = i21 + 1;
                            if (yVar.a() >= i22 * 4) {
                                for (int i23 = 0; i23 < i22; i23++) {
                                    this.f18185i = yVar.G();
                                    this.f18186j = yVar.G();
                                }
                            }
                        }
                        if ((z11 & 8) != 0) {
                            int z12 = yVar.z();
                            if (yVar.a() >= z12) {
                                for (int i24 = 0; i24 < z12; i24++) {
                                    int G10 = (yVar.G() & 12) >> 2;
                                    if (yVar.a() < G10) {
                                        break;
                                    } else {
                                        yVar.N(G10);
                                    }
                                }
                            }
                        }
                    }
                    if (this.f18183g == -1 && this.f18187k) {
                        this.m = (yVar.j() & 4) == 0;
                    }
                    if (!this.f18188l && (i11 = this.f18185i) != -1 && (i12 = this.f18186j) != -1) {
                        androidx.media3.common.b bVar2 = lVar.f17375c;
                        if (i11 != bVar2.u || i12 != bVar2.f21815v) {
                            F f13 = this.f18179c;
                            C5387m a13 = bVar2.a();
                            a13.f58932t = this.f18185i;
                            a13.u = this.f18186j;
                            B.A(a13, f13);
                        }
                        this.f18188l = true;
                    }
                    int a14 = yVar.a();
                    this.f18179c.c(a14, yVar);
                    int i25 = this.f18183g;
                    if (i25 == -1) {
                        this.f18183g = a14;
                    } else {
                        this.f18183g = i25 + a14;
                    }
                    this.f18184h = kc.d.O(90000, this.f18181e, j10, this.f18180d);
                    if (z5) {
                        F f14 = this.f18179c;
                        f14.getClass();
                        f14.d(this.f18184h, this.m ? 1 : 0, this.f18183g, 0, null);
                        this.f18183g = -1;
                        this.f18184h = -9223372036854775807L;
                        this.f18187k = false;
                    }
                    this.f18182f = i10;
                    break;
                }
                break;
        }
    }

    @Override // X2.i
    public final void d(long j10) {
        switch (this.f18177a) {
            case 0:
                P4.y.x(this.f18180d == -9223372036854775807L);
                this.f18180d = j10;
                break;
            default:
                P4.y.x(this.f18180d == -9223372036854775807L);
                this.f18180d = j10;
                break;
        }
    }
}
