package R3;

import C2.M;
import C2.P;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13729a;

    /* renamed from: b, reason: collision with root package name */
    public final M f13730b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f13731c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13732d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13733e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13734f;

    /* renamed from: g, reason: collision with root package name */
    public long f13735g;

    /* renamed from: h, reason: collision with root package name */
    public long f13736h;

    /* renamed from: i, reason: collision with root package name */
    public long f13737i;

    public y(int i10) {
        this.f13729a = i10;
        switch (i10) {
            case 1:
                this.f13730b = new M(0L);
                this.f13735g = -9223372036854775807L;
                this.f13736h = -9223372036854775807L;
                this.f13737i = -9223372036854775807L;
                this.f13731c = new C2.y();
                break;
            default:
                this.f13730b = new M(0L);
                this.f13735g = -9223372036854775807L;
                this.f13736h = -9223372036854775807L;
                this.f13737i = -9223372036854775807L;
                this.f13731c = new C2.y();
                break;
        }
    }

    public static int b(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static long c(C2.y yVar) {
        int i10 = yVar.f2400b;
        if (yVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        yVar.k(0, 9, bArr);
        yVar.M(i10);
        byte b7 = bArr[0];
        if ((b7 & 196) == 68) {
            byte b8 = bArr[2];
            if ((b8 & 4) == 4) {
                byte b10 = bArr[4];
                if ((b10 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j10 = b7;
                    long j11 = b8;
                    return ((j11 & 3) << 13) | ((j10 & 3) << 28) | (((56 & j10) >> 3) << 30) | ((bArr[1] & 255) << 20) | (((j11 & 248) >> 3) << 15) | ((bArr[3] & 255) << 5) | ((b10 & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(k3.o oVar) {
        switch (this.f13729a) {
            case 0:
                byte[] bArr = P.f2294b;
                C2.y yVar = this.f13731c;
                yVar.getClass();
                yVar.K(bArr.length, bArr);
                this.f13732d = true;
                oVar.p();
                break;
            default:
                byte[] bArr2 = P.f2294b;
                C2.y yVar2 = this.f13731c;
                yVar2.getClass();
                yVar2.K(bArr2.length, bArr2);
                this.f13732d = true;
                oVar.p();
                break;
        }
    }
}
