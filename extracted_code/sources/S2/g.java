package S2;

import I2.AbstractC0483a;
import P4.y;
import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class g extends AbstractC0483a {

    /* renamed from: A, reason: collision with root package name */
    public int f14937A;

    /* renamed from: B, reason: collision with root package name */
    public int f14938B;

    /* renamed from: C, reason: collision with root package name */
    public androidx.media3.common.b f14939C;

    /* renamed from: D, reason: collision with root package name */
    public b f14940D;

    /* renamed from: E, reason: collision with root package name */
    public H2.f f14941E;

    /* renamed from: F, reason: collision with root package name */
    public ImageOutput f14942F;

    /* renamed from: G, reason: collision with root package name */
    public Bitmap f14943G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f14944H;

    /* renamed from: I, reason: collision with root package name */
    public f f14945I;

    /* renamed from: J, reason: collision with root package name */
    public f f14946J;

    /* renamed from: K, reason: collision with root package name */
    public int f14947K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f14948L;

    /* renamed from: s, reason: collision with root package name */
    public final Eg.b f14949s;

    /* renamed from: t, reason: collision with root package name */
    public final H2.f f14950t;
    public final ArrayDeque u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f14951v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f14952w;

    /* renamed from: x, reason: collision with root package name */
    public e f14953x;

    /* renamed from: y, reason: collision with root package name */
    public long f14954y;

    /* renamed from: z, reason: collision with root package name */
    public long f14955z;

    public g(Eg.b bVar) {
        super(4);
        this.f14949s = bVar;
        this.f14942F = ImageOutput.f21840a;
        this.f14950t = new H2.f(0);
        this.f14953x = e.f14931c;
        this.u = new ArrayDeque();
        this.f14955z = -9223372036854775807L;
        this.f14954y = -9223372036854775807L;
        this.f14937A = 0;
        this.f14938B = 1;
    }

    @Override // I2.AbstractC0483a
    public final int D(androidx.media3.common.b bVar) {
        this.f14949s.getClass();
        return Eg.b.k(bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x014e, code lost:
    
        if (r14 == ((r0 * r1.f21793M) - 1)) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean G(long r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S2.g.G(long):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r2 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0121, code lost:
    
        if (r4 == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean H(long r13) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S2.g.H(long):boolean");
    }

    public final void I() {
        if (this.f14948L) {
            androidx.media3.common.b bVar = this.f14939C;
            bVar.getClass();
            Eg.b bVar2 = this.f14949s;
            bVar2.getClass();
            int k10 = Eg.b.k(bVar);
            if (k10 != AbstractC0483a.f(4, 0, 0, 0) && k10 != AbstractC0483a.f(3, 0, 0, 0)) {
                throw g(new c(), this.f14939C, false, 4005);
            }
            b bVar3 = this.f14940D;
            if (bVar3 != null) {
                bVar3.release();
            }
            this.f14940D = new b(bVar2.f4282a);
            this.f14948L = false;
        }
    }

    public final void J() {
        this.f14941E = null;
        this.f14937A = 0;
        this.f14955z = -9223372036854775807L;
        b bVar = this.f14940D;
        if (bVar != null) {
            bVar.release();
            this.f14940D = null;
        }
    }

    @Override // I2.AbstractC0483a, I2.o0
    public final void b(int i10, Object obj) {
        if (i10 != 15) {
            return;
        }
        ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
        if (imageOutput == null) {
            imageOutput = ImageOutput.f21840a;
        }
        this.f14942F = imageOutput;
    }

    @Override // I2.AbstractC0483a
    public final String k() {
        return "ImageRenderer";
    }

    @Override // I2.AbstractC0483a
    public final boolean m() {
        return this.f14952w;
    }

    @Override // I2.AbstractC0483a
    public final boolean o() {
        int i10 = this.f14938B;
        if (i10 != 3) {
            return i10 == 0 && this.f14944H;
        }
        return true;
    }

    @Override // I2.AbstractC0483a
    public final void p() {
        this.f14939C = null;
        this.f14953x = e.f14931c;
        this.u.clear();
        J();
        this.f14942F.getClass();
    }

    @Override // I2.AbstractC0483a
    public final void q(boolean z5, boolean z6) {
        this.f14938B = z6 ? 1 : 0;
    }

    @Override // I2.AbstractC0483a
    public final void r(long j10, boolean z5, boolean z6) {
        this.f14938B = Math.min(this.f14938B, 1);
        this.f14952w = false;
        this.f14951v = false;
        this.f14943G = null;
        this.f14945I = null;
        this.f14946J = null;
        this.f14944H = false;
        this.f14941E = null;
        b bVar = this.f14940D;
        if (bVar != null) {
            bVar.flush();
        }
        this.u.clear();
    }

    @Override // I2.AbstractC0483a
    public final void s() {
        J();
    }

    @Override // I2.AbstractC0483a
    public final void t() {
        J();
        this.f14938B = Math.min(this.f14938B, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // I2.AbstractC0483a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(androidx.media3.common.b[] r5, long r6, long r8, c3.C1550C r10) {
        /*
            r4 = this;
            S2.e r5 = r4.f14953x
            long r5 = r5.f14933b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L31
            java.util.ArrayDeque r5 = r4.u
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L26
            long r6 = r4.f14955z
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 == 0) goto L31
            long r2 = r4.f14954y
            int r10 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r10 == 0) goto L26
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L26
            goto L31
        L26:
            S2.e r6 = new S2.e
            long r0 = r4.f14955z
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L31:
            S2.e r5 = new S2.e
            r5.<init>(r0, r8)
            r4.f14953x = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: S2.g.w(androidx.media3.common.b[], long, long, c3.C):void");
    }

    @Override // I2.AbstractC0483a
    public final void z(long j10, long j11) {
        if (this.f14952w) {
            return;
        }
        if (this.f14939C == null) {
            io.sentry.internal.debugmeta.b bVar = this.f7137c;
            bVar.D();
            H2.f fVar = this.f14950t;
            fVar.k();
            int y6 = y(bVar, fVar, 2);
            if (y6 != -5) {
                if (y6 == -4) {
                    y.x(fVar.b(4));
                    this.f14951v = true;
                    this.f14952w = true;
                    return;
                }
                return;
            }
            androidx.media3.common.b bVar2 = (androidx.media3.common.b) bVar.f49153c;
            bVar2.getClass();
            this.f14939C = bVar2;
            this.f14948L = true;
        }
        if (this.f14940D == null) {
            I();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (G(j10)) {
            }
            while (H(j10)) {
            }
            Trace.endSection();
        } catch (c e10) {
            throw g(e10, null, false, 4003);
        }
    }
}
