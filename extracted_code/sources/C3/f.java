package C3;

import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.List;
import k3.E;
import k3.F;
import k3.G;
import z2.C5387m;
import z2.D;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: P, reason: collision with root package name */
    public byte[] f2441P;

    /* renamed from: V, reason: collision with root package name */
    public G f2447V;

    /* renamed from: X, reason: collision with root package name */
    public boolean f2449X;

    /* renamed from: a, reason: collision with root package name */
    public boolean f2452a;

    /* renamed from: a0, reason: collision with root package name */
    public F f2453a0;

    /* renamed from: b, reason: collision with root package name */
    public String f2454b;
    public androidx.media3.common.b b0;

    /* renamed from: c, reason: collision with root package name */
    public String f2455c;
    public int c0;

    /* renamed from: d, reason: collision with root package name */
    public int f2456d;

    /* renamed from: e, reason: collision with root package name */
    public int f2457e;

    /* renamed from: f, reason: collision with root package name */
    public int f2458f;

    /* renamed from: g, reason: collision with root package name */
    public int f2459g;

    /* renamed from: h, reason: collision with root package name */
    public int f2460h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2461i;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f2462j;

    /* renamed from: k, reason: collision with root package name */
    public E f2463k;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f2464l;
    public DrmInitData m;
    public int n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f2465o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f2466p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f2467q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f2468r = -1;

    /* renamed from: s, reason: collision with root package name */
    public int f2469s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f2470t = -1;
    public float u = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: v, reason: collision with root package name */
    public float f2471v = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: w, reason: collision with root package name */
    public float f2472w = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: x, reason: collision with root package name */
    public byte[] f2473x = null;

    /* renamed from: y, reason: collision with root package name */
    public int f2474y = -1;

    /* renamed from: z, reason: collision with root package name */
    public boolean f2475z = false;

    /* renamed from: A, reason: collision with root package name */
    public int f2426A = -1;

    /* renamed from: B, reason: collision with root package name */
    public int f2427B = -1;

    /* renamed from: C, reason: collision with root package name */
    public int f2428C = -1;

    /* renamed from: D, reason: collision with root package name */
    public int f2429D = 1000;

    /* renamed from: E, reason: collision with root package name */
    public int f2430E = 200;

    /* renamed from: F, reason: collision with root package name */
    public float f2431F = -1.0f;

    /* renamed from: G, reason: collision with root package name */
    public float f2432G = -1.0f;

    /* renamed from: H, reason: collision with root package name */
    public float f2433H = -1.0f;

    /* renamed from: I, reason: collision with root package name */
    public float f2434I = -1.0f;

    /* renamed from: J, reason: collision with root package name */
    public float f2435J = -1.0f;

    /* renamed from: K, reason: collision with root package name */
    public float f2436K = -1.0f;

    /* renamed from: L, reason: collision with root package name */
    public float f2437L = -1.0f;

    /* renamed from: M, reason: collision with root package name */
    public float f2438M = -1.0f;

    /* renamed from: N, reason: collision with root package name */
    public float f2439N = -1.0f;

    /* renamed from: O, reason: collision with root package name */
    public float f2440O = -1.0f;

    /* renamed from: Q, reason: collision with root package name */
    public int f2442Q = 1;

    /* renamed from: R, reason: collision with root package name */
    public int f2443R = -1;

    /* renamed from: S, reason: collision with root package name */
    public int f2444S = JosStatusCodes.RTN_CODE_COMMON_ERROR;

    /* renamed from: T, reason: collision with root package name */
    public long f2445T = 0;

    /* renamed from: U, reason: collision with root package name */
    public long f2446U = 0;

    /* renamed from: W, reason: collision with root package name */
    public boolean f2448W = false;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f2450Y = true;

    /* renamed from: Z, reason: collision with root package name */
    public String f2451Z = "eng";

    public static void a(f fVar) {
        fVar.f2453a0.getClass();
    }

    public static void b(f fVar, SparseArray sparseArray, long j10, long j11, long j12) {
        List list;
        char c2;
        long j13;
        int i10;
        long j14;
        double d7;
        int i11;
        long j15;
        long j16;
        D a2;
        if (fVar.f2457e != 2 || (list = (List) sparseArray.get(fVar.f2456d)) == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            c2 = 0;
            j14 = -9223372036854775807L;
            j13 = -9223372036854775807L;
            i10 = 1;
        } else {
            int min = Math.min(list.size(), 20);
            double d8 = 0.0d;
            int i12 = 0;
            int i13 = -1;
            while (true) {
                if (i12 >= min) {
                    c2 = 0;
                    j13 = -9223372036854775807L;
                    i10 = 1;
                    break;
                }
                d dVar = (d) list.get(i12);
                long j17 = dVar.f2419a;
                j13 = -9223372036854775807L;
                long j18 = dVar.f2421c;
                c2 = 0;
                i10 = 1;
                long j19 = dVar.f2420b;
                if (j17 > 10000000) {
                    break;
                }
                if (i12 < list.size() - 1) {
                    d dVar2 = (d) list.get(i12 + 1);
                    d7 = d8;
                    i11 = min;
                    j15 = (dVar2.f2420b + dVar2.f2421c) - (j19 + j18);
                    j16 = dVar2.f2419a - j17;
                } else {
                    d7 = d8;
                    i11 = min;
                    j15 = (j11 + j12) - (j19 + j18);
                    j16 = j10 - j17;
                }
                if (j16 > 0) {
                    double d10 = j15 / j16;
                    if (d10 > d7) {
                        d7 = d10;
                        i13 = i12;
                    }
                }
                i12++;
                min = i11;
                d8 = d7;
            }
            j14 = i13 == -1 ? j13 : ((d) list.get(i13)).f2419a;
        }
        if (j14 != j13) {
            androidx.media3.common.b bVar = fVar.b0;
            bVar.getClass();
            D d11 = bVar.f21808l;
            t3.c cVar = new t3.c(j14);
            if (d11 == null) {
                InterfaceC5374C[] interfaceC5374CArr = new InterfaceC5374C[i10];
                interfaceC5374CArr[c2] = cVar;
                a2 = new D(interfaceC5374CArr);
            } else {
                InterfaceC5374C[] interfaceC5374CArr2 = new InterfaceC5374C[i10];
                interfaceC5374CArr2[c2] = cVar;
                a2 = d11.a(interfaceC5374CArr2);
            }
            C5387m a10 = fVar.b0.a();
            a10.f58925k = a2;
            fVar.b0 = new androidx.media3.common.b(a10);
        }
    }

    public static boolean f(f fVar, boolean z5) {
        return "A_OPUS".equals(fVar.f2455c) ? z5 : fVar.f2459g > 0;
    }

    public final byte[] g(String str) {
        byte[] bArr = this.f2464l;
        if (bArr != null) {
            return bArr;
        }
        throw z2.F.a(null, "Missing CodecPrivate for codec " + str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x04ff, code lost:
    
        if (r1.t() == r6.getLeastSignificantBits()) goto L280;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x057f  */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v91, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v94 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(int r28) {
        /*
            Method dump skipped, instructions count: 2128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C3.f.h(int):void");
    }

    public final void i() {
        G g8 = this.f2447V;
        if (g8 != null) {
            g8.a(this.f2453a0, this.f2463k);
        }
    }

    public final void j() {
        G g8 = this.f2447V;
        if (g8 != null) {
            g8.b();
        }
    }
}
