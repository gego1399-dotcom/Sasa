package X2;

import C2.AbstractC0209b;
import C2.P;
import C2.y;
import D2.r;
import W2.C1032i;
import W2.l;
import java.util.Locale;
import k3.F;
import k3.p;

/* loaded from: classes3.dex */
public final class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18189a;

    /* renamed from: b, reason: collision with root package name */
    public final y f18190b;

    /* renamed from: c, reason: collision with root package name */
    public final y f18191c;

    /* renamed from: d, reason: collision with root package name */
    public final l f18192d;

    /* renamed from: e, reason: collision with root package name */
    public F f18193e;

    /* renamed from: f, reason: collision with root package name */
    public int f18194f;

    /* renamed from: g, reason: collision with root package name */
    public long f18195g;

    /* renamed from: h, reason: collision with root package name */
    public int f18196h;

    /* renamed from: i, reason: collision with root package name */
    public int f18197i;

    /* renamed from: j, reason: collision with root package name */
    public long f18198j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f18199k;

    public e(l lVar, int i10) {
        this.f18189a = i10;
        switch (i10) {
            case 1:
                this.f18190b = new y();
                this.f18191c = new y(r.f3226a);
                this.f18192d = lVar;
                this.f18195g = -9223372036854775807L;
                this.f18196h = -1;
                break;
            default:
                this.f18191c = new y(r.f3226a);
                this.f18192d = lVar;
                this.f18190b = new y();
                this.f18195g = -9223372036854775807L;
                this.f18196h = -1;
                break;
        }
    }

    private final void e(long j10) {
    }

    private final void f(long j10) {
    }

    @Override // X2.i
    public final void a(long j10, long j11) {
        switch (this.f18189a) {
            case 0:
                this.f18195g = j10;
                this.f18197i = 0;
                this.f18198j = j11;
                break;
            default:
                this.f18195g = j10;
                this.f18197i = 0;
                this.f18198j = j11;
                break;
        }
    }

    @Override // X2.i
    public final void b(p pVar, int i10) {
        int i11 = this.f18189a;
        l lVar = this.f18192d;
        switch (i11) {
            case 0:
                F B10 = pVar.B(i10, 2);
                this.f18193e = B10;
                String str = P.f2293a;
                B10.b(lVar.f17375c);
                break;
            default:
                F B11 = pVar.B(i10, 2);
                this.f18193e = B11;
                B11.b(lVar.f17375c);
                break;
        }
    }

    @Override // X2.i
    public final void c(y yVar, long j10, int i10, boolean z5) {
        int i11;
        int i12;
        int i13 = this.f18189a;
        y yVar2 = this.f18190b;
        switch (i13) {
            case 0:
                try {
                    int i14 = yVar.f2399a[0] & 31;
                    this.f18193e.getClass();
                    if (i14 != 28) {
                        this.f18199k = false;
                        this.f18197i = 0;
                    }
                    if (i14 > 0 && i14 < 24) {
                        int a2 = yVar.a();
                        this.f18197i = g() + this.f18197i;
                        this.f18193e.c(a2, yVar);
                        this.f18197i += a2;
                        this.f18194f = (yVar.f2399a[0] & 31) == 5 ? 1 : 0;
                    } else if (i14 == 24) {
                        yVar.z();
                        while (yVar.a() > 4) {
                            int G5 = yVar.G();
                            this.f18197i = g() + this.f18197i;
                            this.f18193e.c(G5, yVar);
                            this.f18197i += G5;
                        }
                        this.f18194f = 0;
                    } else {
                        if (i14 != 28) {
                            throw z2.F.b(String.format("RTP H264 packetization mode [%d] not supported.", Integer.valueOf(i14)), null);
                        }
                        byte[] bArr = yVar.f2399a;
                        byte b7 = bArr[0];
                        byte b8 = bArr[1];
                        int i15 = (b7 & 224) | (b8 & 31);
                        boolean z6 = (b8 & 128) > 0;
                        boolean z10 = (b8 & 64) > 0;
                        if (z6) {
                            i12 = 0;
                            this.f18199k = false;
                            this.f18197i = 0;
                            this.f18197i = g();
                            byte[] bArr2 = yVar.f2399a;
                            i11 = 1;
                            bArr2[1] = (byte) i15;
                            yVar2.getClass();
                            yVar2.K(bArr2.length, bArr2);
                            yVar2.M(1);
                        } else {
                            i11 = 1;
                            i12 = 0;
                            if (!this.f18199k) {
                                int a10 = C1032i.a(this.f18196h);
                                if (i10 != a10) {
                                    this.f18199k = true;
                                    String str = P.f2293a;
                                    Locale locale = Locale.US;
                                    AbstractC0209b.g("RtpH264Reader", j0.f.e(a10, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                                } else {
                                    byte[] bArr3 = yVar.f2399a;
                                    yVar2.getClass();
                                    yVar2.K(bArr3.length, bArr3);
                                    yVar2.M(2);
                                }
                            }
                        }
                        int a11 = yVar2.a();
                        this.f18193e.c(a11, yVar2);
                        this.f18197i += a11;
                        if (z10) {
                            if ((i15 & 31) == 5) {
                                i12 = i11;
                            }
                            this.f18194f = i12;
                        }
                    }
                    if (this.f18195g == -9223372036854775807L) {
                        this.f18195g = j10;
                    }
                    if (z5 && !this.f18199k) {
                        this.f18193e.d(kc.d.O(90000, this.f18198j, j10, this.f18195g), this.f18194f, this.f18197i, 0, null);
                    }
                    this.f18196h = i10;
                    return;
                } catch (IndexOutOfBoundsException e10) {
                    throw z2.F.b(null, e10);
                }
            default:
                byte[] bArr4 = yVar.f2399a;
                if (bArr4.length == 0) {
                    throw z2.F.b("Empty RTP data packet.", null);
                }
                int i16 = (bArr4[0] >> 1) & 63;
                this.f18193e.getClass();
                if (i16 != 49) {
                    this.f18199k = false;
                    this.f18197i = 0;
                }
                if (i16 >= 0 && i16 < 48) {
                    int a12 = yVar.a();
                    this.f18197i = h() + this.f18197i;
                    this.f18193e.c(a12, yVar);
                    this.f18197i += a12;
                    int i17 = (yVar.f2399a[0] >> 1) & 63;
                    this.f18194f = (i17 == 19 || i17 == 20) ? 1 : 0;
                } else if (i16 == 48) {
                    yVar.M(2);
                    int i18 = 0;
                    while (yVar.a() > 2) {
                        int G10 = yVar.G();
                        int i19 = (yVar.f2399a[yVar.f2400b] & 126) >> 1;
                        if (yVar.a() < G10) {
                            throw z2.F.b("Malformed Aggregation Packet. NAL unit size exceeds packet size.", null);
                        }
                        this.f18197i = h() + this.f18197i;
                        this.f18193e.c(G10, yVar);
                        this.f18197i += G10;
                        this.f18194f |= (i19 == 19 || i19 == 20) ? 1 : 0;
                        i18++;
                    }
                    if (yVar.a() > 0) {
                        throw z2.F.b("Malformed Aggregation Packet. Packet size exceeds NAL unit size.", null);
                    }
                    if (i18 < 2) {
                        throw z2.F.b("Aggregation Packet must contain at least 2 NAL units.", null);
                    }
                } else {
                    if (i16 != 49) {
                        throw z2.F.b(String.format("RTP H265 payload type [%d] not supported.", Integer.valueOf(i16)), null);
                    }
                    byte[] bArr5 = yVar.f2399a;
                    if (bArr5.length < 3) {
                        throw z2.F.b("Malformed FU header.", null);
                    }
                    int i20 = bArr5[1] & 7;
                    byte b10 = bArr5[2];
                    int i21 = b10 & 63;
                    boolean z11 = (b10 & 128) > 0;
                    boolean z12 = (b10 & 64) > 0;
                    if (z11) {
                        this.f18199k = false;
                        this.f18197i = 0;
                        this.f18197i = h();
                        byte[] bArr6 = (byte[]) yVar.f2399a.clone();
                        yVar2.getClass();
                        yVar2.K(bArr6.length, bArr6);
                        byte[] bArr7 = yVar2.f2399a;
                        bArr7[1] = (byte) ((i21 << 1) & 127);
                        bArr7[2] = (byte) i20;
                        yVar2.M(1);
                    } else if (!this.f18199k) {
                        int i22 = (this.f18196h + 1) % 65535;
                        if (i10 != i22) {
                            this.f18199k = true;
                            String str2 = P.f2293a;
                            Locale locale2 = Locale.US;
                            AbstractC0209b.g("RtpH265Reader", j0.f.e(i22, i10, "Received RTP packet with unexpected sequence number. Expected: ", "; received: ", ". Dropping packet."));
                        } else {
                            yVar2.getClass();
                            yVar2.K(bArr5.length, bArr5);
                            yVar2.M(3);
                        }
                    }
                    int a13 = yVar2.a();
                    this.f18193e.c(a13, yVar2);
                    this.f18197i += a13;
                    if (z12) {
                        this.f18194f = (i21 == 19 || i21 == 20) ? 1 : 0;
                    }
                }
                if (this.f18195g == -9223372036854775807L) {
                    this.f18195g = j10;
                }
                if (z5 && !this.f18199k) {
                    this.f18193e.d(kc.d.O(90000, this.f18198j, j10, this.f18195g), this.f18194f, this.f18197i, 0, null);
                }
                this.f18196h = i10;
                return;
        }
    }

    @Override // X2.i
    public final void d(long j10) {
        int i10 = this.f18189a;
    }

    public int g() {
        y yVar = this.f18191c;
        yVar.M(0);
        int a2 = yVar.a();
        F f6 = this.f18193e;
        f6.getClass();
        f6.c(a2, yVar);
        return a2;
    }

    public int h() {
        y yVar = this.f18191c;
        yVar.M(0);
        int a2 = yVar.a();
        F f6 = this.f18193e;
        f6.getClass();
        f6.c(a2, yVar);
        return a2;
    }
}
