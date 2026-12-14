package S3;

import C2.P;
import C2.y;
import java.math.RoundingMode;
import k3.F;
import k3.p;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class a implements b {
    public static final int[] m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    public static final int[] n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* renamed from: a, reason: collision with root package name */
    public final p f14956a;

    /* renamed from: b, reason: collision with root package name */
    public final F f14957b;

    /* renamed from: c, reason: collision with root package name */
    public final e f14958c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14959d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f14960e;

    /* renamed from: f, reason: collision with root package name */
    public final y f14961f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14962g;

    /* renamed from: h, reason: collision with root package name */
    public final androidx.media3.common.b f14963h;

    /* renamed from: i, reason: collision with root package name */
    public int f14964i;

    /* renamed from: j, reason: collision with root package name */
    public long f14965j;

    /* renamed from: k, reason: collision with root package name */
    public int f14966k;

    /* renamed from: l, reason: collision with root package name */
    public long f14967l;

    public a(p pVar, F f6, e eVar) {
        this.f14956a = pVar;
        this.f14957b = f6;
        this.f14958c = eVar;
        int i10 = eVar.f14985c;
        int max = Math.max(1, i10 / 10);
        this.f14962g = max;
        y yVar = new y((byte[]) eVar.f14988f);
        yVar.s();
        int s6 = yVar.s();
        this.f14959d = s6;
        int i11 = eVar.f14984b;
        int i12 = eVar.f14986d;
        int i13 = (((i12 - (i11 * 4)) * 8) / (eVar.f14987e * i11)) + 1;
        if (s6 != i13) {
            throw z2.F.a(null, "Expected frames per block: " + i13 + "; got: " + s6);
        }
        int g8 = P.g(max, s6);
        this.f14960e = new byte[g8 * i12];
        this.f14961f = new y(s6 * 2 * i11 * g8);
        int i14 = ((i12 * i10) * 8) / s6;
        C5387m c5387m = new C5387m();
        c5387m.m = E.p("audio/raw");
        c5387m.f58922h = i14;
        c5387m.f58923i = i14;
        c5387m.n = max * 2 * i11;
        c5387m.f58905E = i11;
        c5387m.f58906F = i10;
        c5387m.f58907G = 2;
        this.f14963h = new androidx.media3.common.b(c5387m);
    }

    @Override // S3.b
    public final void a(int i10, long j10) {
        h hVar = new h(this.f14958c, this.f14959d, i10, j10);
        this.f14956a.q(hVar);
        androidx.media3.common.b bVar = this.f14963h;
        F f6 = this.f14957b;
        f6.b(bVar);
        f6.e(hVar.f14997e);
    }

    @Override // S3.b
    public final void b(long j10) {
        this.f14964i = 0;
        this.f14965j = j10;
        this.f14966k = 0;
        this.f14967l = 0L;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0045 A[ADDED_TO_REGION, EDGE_INSN: B:49:0x0045->B:14:0x0045 BREAK  A[LOOP:0: B:5:0x0023->B:11:0x003f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003c -> B:3:0x0020). Please report as a decompilation issue!!! */
    @Override // S3.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(k3.o r25, long r26) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S3.a.c(k3.o, long):boolean");
    }

    public final void d(int i10) {
        long j10 = this.f14965j;
        long j11 = this.f14967l;
        e eVar = this.f14958c;
        long j12 = eVar.f14985c;
        String str = P.f2293a;
        long Z10 = j10 + P.Z(j11, 1000000L, j12, RoundingMode.DOWN);
        int i11 = i10 * 2 * eVar.f14984b;
        this.f14957b.d(Z10, 1, i11, this.f14966k - i11, null);
        this.f14967l += i10;
        this.f14966k -= i11;
    }
}
