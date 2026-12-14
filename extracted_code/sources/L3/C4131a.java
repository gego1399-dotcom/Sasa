package l3;

import C2.P;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import k3.F;
import k3.m;
import k3.n;
import k3.o;
import k3.p;
import k3.w;
import k3.y;

/* renamed from: l3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4131a implements n {

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f51218q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f51219r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f51220s;

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f51221t;

    /* renamed from: b, reason: collision with root package name */
    public final m f51223b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f51224c;

    /* renamed from: d, reason: collision with root package name */
    public long f51225d;

    /* renamed from: e, reason: collision with root package name */
    public int f51226e;

    /* renamed from: f, reason: collision with root package name */
    public int f51227f;

    /* renamed from: h, reason: collision with root package name */
    public int f51229h;

    /* renamed from: i, reason: collision with root package name */
    public long f51230i;

    /* renamed from: j, reason: collision with root package name */
    public p f51231j;

    /* renamed from: k, reason: collision with root package name */
    public F f51232k;

    /* renamed from: l, reason: collision with root package name */
    public F f51233l;
    public y m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public long f51234o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f51235p;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f51222a = new byte[1];

    /* renamed from: g, reason: collision with root package name */
    public int f51228g = -1;

    static {
        String str = P.f2293a;
        Charset charset = StandardCharsets.UTF_8;
        f51220s = "#!AMR\n".getBytes(charset);
        f51221t = "#!AMR-WB\n".getBytes(charset);
    }

    public C4131a() {
        m mVar = new m();
        this.f51223b = mVar;
        this.f51233l = mVar;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f51225d = 0L;
        this.f51226e = 0;
        this.f51227f = 0;
        this.f51234o = j11;
        y yVar = this.m;
        if (!(yVar instanceof w)) {
            if (j10 == 0 || !(yVar instanceof D3.a)) {
                this.f51230i = 0L;
                return;
            } else {
                this.f51230i = ((D3.a) yVar).i(j10);
                return;
            }
        }
        long a2 = ((w) yVar).a(j10);
        this.f51230i = a2;
        if (Math.abs(this.f51234o - a2) < 20000) {
            return;
        }
        this.n = true;
        this.f51233l = this.f51223b;
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f51231j = pVar;
        F B10 = pVar.B(0, 1);
        this.f51232k = B10;
        this.f51233l = B10;
        pVar.y();
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        return g(oVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0106  */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r13, fe.C3304a r14) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.C4131a.d(k3.o, fe.a):int");
    }

    public final int f(o oVar) {
        boolean z5;
        oVar.p();
        byte[] bArr = this.f51222a;
        oVar.b(0, 1, bArr);
        byte b7 = bArr[0];
        if ((b7 & 131) > 0) {
            throw z2.F.a(null, "Invalid padding bits for frame header " + ((int) b7));
        }
        int i10 = (b7 >> 3) & 15;
        if (i10 >= 0 && i10 <= 15 && (((z5 = this.f51224c) && (i10 < 10 || i10 > 13)) || (!z5 && (i10 < 12 || i10 > 14)))) {
            return z5 ? f51219r[i10] : f51218q[i10];
        }
        StringBuilder sb2 = new StringBuilder("Illegal AMR ");
        sb2.append(this.f51224c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw z2.F.a(null, sb2.toString());
    }

    public final boolean g(o oVar) {
        oVar.p();
        byte[] bArr = f51220s;
        byte[] bArr2 = new byte[bArr.length];
        oVar.b(0, bArr.length, bArr2);
        if (Arrays.equals(bArr2, bArr)) {
            this.f51224c = false;
            oVar.z(bArr.length);
            return true;
        }
        oVar.p();
        byte[] bArr3 = f51221t;
        byte[] bArr4 = new byte[bArr3.length];
        oVar.b(0, bArr3.length, bArr4);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f51224c = true;
        oVar.z(bArr3.length);
        return true;
    }

    @Override // k3.n
    public final void release() {
    }
}
