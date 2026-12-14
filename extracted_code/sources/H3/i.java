package H3;

import C2.P;
import C2.y;
import java.util.ArrayList;
import k3.F;
import k3.p;
import k3.w;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class i implements k3.n {

    /* renamed from: a, reason: collision with root package name */
    public final m f6138a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.b f6139b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6140c;

    /* renamed from: f, reason: collision with root package name */
    public F f6143f;

    /* renamed from: g, reason: collision with root package name */
    public int f6144g;

    /* renamed from: h, reason: collision with root package name */
    public int f6145h;

    /* renamed from: i, reason: collision with root package name */
    public long[] f6146i;

    /* renamed from: j, reason: collision with root package name */
    public long f6147j;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f6142e = P.f2294b;

    /* renamed from: d, reason: collision with root package name */
    public final y f6141d = new y();

    public i(m mVar, androidx.media3.common.b bVar) {
        androidx.media3.common.b bVar2;
        this.f6138a = mVar;
        if (bVar != null) {
            C5387m a2 = bVar.a();
            a2.m = E.p("application/x-media3-cues");
            a2.f58924j = bVar.n;
            a2.f58911K = mVar.H();
            bVar2 = new androidx.media3.common.b(a2);
        } else {
            bVar2 = null;
        }
        this.f6139b = bVar2;
        this.f6140c = new ArrayList();
        this.f6145h = 0;
        this.f6146i = P.f2295c;
        this.f6147j = -9223372036854775807L;
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        int i10 = this.f6145h;
        P4.y.x((i10 == 0 || i10 == 5) ? false : true);
        this.f6147j = j11;
        if (this.f6145h == 2) {
            this.f6145h = 1;
        }
        if (this.f6145h == 4) {
            this.f6145h = 3;
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        P4.y.x(this.f6145h == 0);
        F B10 = pVar.B(0, 3);
        this.f6143f = B10;
        androidx.media3.common.b bVar = this.f6139b;
        if (bVar != null) {
            B10.b(bVar);
            pVar.y();
            pVar.q(new w(-9223372036854775807L, new long[]{0}, new long[]{0}));
        }
        this.f6145h = 1;
    }

    @Override // k3.n
    public final boolean c(k3.o oVar) {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0077, code lost:
    
        if (r20.f6144g != r14) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r2 == (-1)) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007e, code lost:
    
        r4 = r20.f6147j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0082, code lost:
    
        if (r4 == (-9223372036854775807L)) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0084, code lost:
    
        r2 = new H3.l(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008f, code lost:
    
        r20.f6138a.h(r20.f6142e, 0, r20.f6144g, r2, new Ch.d(4, r20));
        java.util.Collections.sort(r11);
        r20.f6146i = new long[r11.size()];
        r2 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b5, code lost:
    
        if (r2 >= r11.size()) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b7, code lost:
    
        r20.f6146i[r2] = ((H3.h) r11.get(r2)).f6136a;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c8, code lost:
    
        r20.f6142e = C2.P.f2294b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00cc, code lost:
    
        r20.f6145h = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x008c, code lost:
    
        r2 = H3.l.f6150c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d5, code lost:
    
        throw z2.F.a(r0, "SubtitleParser failed.");
     */
    @Override // k3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(k3.o r21, fe.C3304a r22) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H3.i.d(k3.o, fe.a):int");
    }

    public final void f(h hVar) {
        this.f6143f.getClass();
        byte[] bArr = hVar.f6137b;
        int length = bArr.length;
        y yVar = this.f6141d;
        yVar.getClass();
        yVar.K(bArr.length, bArr);
        this.f6143f.c(length, yVar);
        this.f6143f.d(hVar.f6136a, 1, length, 0, null);
    }

    @Override // k3.n
    public final void release() {
        if (this.f6145h == 5) {
            return;
        }
        this.f6138a.reset();
        this.f6145h = 5;
    }
}
