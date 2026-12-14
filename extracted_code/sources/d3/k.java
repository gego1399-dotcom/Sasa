package D3;

import C2.P;
import C2.y;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import z2.D;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Lh.d f3277a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3278b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3279c;

    /* renamed from: d, reason: collision with root package name */
    public final g f3280d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3281e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3282f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f3283g;

    public k(Lh.d dVar, long j10, long j11, long[] jArr, g gVar, int i10, int i11) {
        Lh.d dVar2 = new Lh.d();
        dVar2.f9847a = dVar.f9847a;
        dVar2.f9848b = dVar.f9848b;
        dVar2.f9849c = dVar.f9849c;
        dVar2.f9850d = dVar.f9850d;
        dVar2.f9851e = dVar.f9851e;
        dVar2.f9852f = dVar.f9852f;
        dVar2.f9853g = dVar.f9853g;
        this.f3277a = dVar2;
        this.f3278b = j10;
        this.f3279c = j11;
        this.f3283g = jArr;
        this.f3280d = gVar;
        this.f3281e = i10;
        this.f3282f = i11;
    }

    public static k c(Lh.d dVar, y yVar) {
        long[] jArr;
        int i10;
        int i11;
        int m = yVar.m();
        int D10 = (m & 1) != 0 ? yVar.D() : -1;
        long B10 = (m & 2) != 0 ? yVar.B() : -1L;
        if ((m & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr2[i12] = yVar.z();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((m & 8) != 0) {
            yVar.N(4);
        }
        if (yVar.a() >= 24) {
            yVar.N(11);
            float intBitsToFloat = Float.intBitsToFloat(yVar.m());
            int G5 = yVar.G();
            int G10 = yVar.G();
            f a2 = f.a(G5);
            f a10 = f.a(G10);
            r5 = (intBitsToFloat <= BitmapDescriptorFactory.HUE_RED && a2 == null && a10 == null) ? null : new g(intBitsToFloat, a2, a10);
            yVar.N(2);
            int C9 = yVar.C();
            i11 = C9 & 4095;
            i10 = (16773120 & C9) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new k(dVar, D10, B10, jArr, r5, i10, i11);
    }

    public final long a() {
        long j10 = this.f3278b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        return P.X(this.f3277a.f9850d, (j10 * r0.f9853g) - 1);
    }

    public final D b() {
        g gVar = this.f3280d;
        if (gVar != null) {
            return new D(gVar);
        }
        return null;
    }
}
