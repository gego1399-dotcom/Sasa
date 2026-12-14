package P2;

import C2.M;
import C2.y;
import F2.InterfaceC0375h;
import R3.D;
import android.net.Uri;
import androidx.media3.common.DrmInitData;
import hd.F;
import hd.J;
import hd.l0;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import y3.C5299i;

/* loaded from: classes3.dex */
public final class j extends d3.m {

    /* renamed from: M, reason: collision with root package name */
    public static final AtomicInteger f12067M = new AtomicInteger();

    /* renamed from: A, reason: collision with root package name */
    public final boolean f12068A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f12069B;

    /* renamed from: C, reason: collision with root package name */
    public b f12070C;

    /* renamed from: D, reason: collision with root package name */
    public q f12071D;

    /* renamed from: E, reason: collision with root package name */
    public int f12072E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f12073F;

    /* renamed from: G, reason: collision with root package name */
    public volatile boolean f12074G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f12075H;

    /* renamed from: I, reason: collision with root package name */
    public J f12076I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12077J;

    /* renamed from: K, reason: collision with root package name */
    public long f12078K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f12079L;

    /* renamed from: k, reason: collision with root package name */
    public final int f12080k;

    /* renamed from: l, reason: collision with root package name */
    public final int f12081l;
    public final Uri m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final int f12082o;

    /* renamed from: p, reason: collision with root package name */
    public final InterfaceC0375h f12083p;

    /* renamed from: q, reason: collision with root package name */
    public final F2.l f12084q;

    /* renamed from: r, reason: collision with root package name */
    public final b f12085r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f12086s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f12087t;
    public final M u;

    /* renamed from: v, reason: collision with root package name */
    public final c f12088v;

    /* renamed from: w, reason: collision with root package name */
    public final List f12089w;

    /* renamed from: x, reason: collision with root package name */
    public final DrmInitData f12090x;

    /* renamed from: y, reason: collision with root package name */
    public final C5299i f12091y;

    /* renamed from: z, reason: collision with root package name */
    public final y f12092z;

    public j(c cVar, InterfaceC0375h interfaceC0375h, F2.l lVar, androidx.media3.common.b bVar, boolean z5, InterfaceC0375h interfaceC0375h2, F2.l lVar2, boolean z6, Uri uri, List list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z10, int i12, boolean z11, boolean z12, M m, DrmInitData drmInitData, b bVar2, C5299i c5299i, y yVar, boolean z13, boolean z14, J2.i iVar) {
        super(interfaceC0375h, lVar, bVar, i10, obj, j10, j11, j12);
        this.f12068A = z5;
        this.f12082o = i11;
        this.f12078K = z10 ? j11 - j10 : -9223372036854775807L;
        this.f12081l = i12;
        this.f12084q = lVar2;
        this.f12083p = interfaceC0375h2;
        this.f12073F = lVar2 != null;
        this.f12069B = z6;
        this.m = uri;
        this.f12086s = z12;
        this.u = m;
        this.f12087t = z11;
        this.f12088v = cVar;
        this.f12089w = list;
        this.f12090x = drmInitData;
        this.f12085r = bVar2;
        this.f12091y = c5299i;
        this.f12092z = yVar;
        this.f12079L = z13;
        this.n = z14;
        F f6 = J.f46228b;
        this.f12076I = l0.f46302e;
        this.f12080k = f12067M.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (za.f.C0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // g3.l
    public final void b() {
        b bVar;
        this.f12071D.getClass();
        if (this.f12070C == null && (bVar = this.f12085r) != null) {
            k3.n nVar = bVar.f12032a;
            if ((nVar instanceof D) || (nVar instanceof E3.n)) {
                this.f12070C = bVar;
                this.f12073F = false;
            }
        }
        F2.l lVar = this.f12084q;
        InterfaceC0375h interfaceC0375h = this.f12083p;
        if (this.f12073F) {
            interfaceC0375h.getClass();
            lVar.getClass();
            d(interfaceC0375h, lVar, this.f12069B, false);
            this.f12072E = 0;
            this.f12073F = false;
        }
        if (this.f12074G) {
            return;
        }
        if (!this.f12087t) {
            d(this.f41772i, this.f41765b, this.f12068A, true);
        }
        this.f12075H = !this.f12074G;
    }

    @Override // d3.m
    public final boolean c() {
        throw null;
    }

    public final void d(InterfaceC0375h interfaceC0375h, F2.l lVar, boolean z5, boolean z6) {
        F2.l b7;
        boolean z10;
        long j10;
        if (z5) {
            z10 = this.f12072E != 0;
            b7 = lVar;
        } else {
            b7 = lVar.b(this.f12072E);
            z10 = false;
        }
        try {
            k3.k h6 = h(interfaceC0375h, b7, z6);
            if (z10) {
                h6.k(this.f12072E, false);
            }
            do {
                try {
                    try {
                        if (this.f12074G) {
                            break;
                        }
                    } catch (Throwable th2) {
                        this.f12072E = (int) (h6.f50472d - lVar.f4847f);
                        throw th2;
                    }
                } catch (EOFException e10) {
                    if ((this.f41767d.f21802f & 16384) == 0) {
                        throw e10;
                    }
                    this.f12070C.f12032a.a(0L, 0L);
                    j10 = h6.f50472d;
                }
            } while (this.f12070C.f12032a.d(h6, b.f12031f) == 0);
            j10 = h6.f50472d;
            this.f12072E = (int) (j10 - lVar.f4847f);
        } finally {
            Rj.J.h(interfaceC0375h);
        }
    }

    public final int f(int i10) {
        P4.y.x(!this.f12079L);
        if (i10 >= this.f12076I.size()) {
            return 0;
        }
        return ((Integer) this.f12076I.get(i10)).intValue();
    }

    public final boolean g() {
        return this.f12078K != -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x02a1, code lost:
    
        if (((P2.s) r4).f12194c.isEmpty() == false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x00a8, code lost:
    
        if (((y3.C5304n) r13).f58234b.equals("com.apple.streaming.transportStreamTimestamp") != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final k3.k h(F2.InterfaceC0375h r34, F2.l r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.j.h(F2.h, F2.l, boolean):k3.k");
    }

    @Override // g3.l
    public final void k() {
        this.f12074G = true;
    }
}
