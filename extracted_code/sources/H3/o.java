package H3;

import A.B;
import C2.AbstractC0209b;
import C2.P;
import C2.y;
import java.io.EOFException;
import k3.F;
import z2.C5387m;
import z2.E;
import z2.InterfaceC5383i;

/* loaded from: classes3.dex */
public final class o implements F {

    /* renamed from: a, reason: collision with root package name */
    public final F f6156a;

    /* renamed from: b, reason: collision with root package name */
    public final k f6157b;

    /* renamed from: g, reason: collision with root package name */
    public m f6162g;

    /* renamed from: h, reason: collision with root package name */
    public androidx.media3.common.b f6163h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6164i;

    /* renamed from: d, reason: collision with root package name */
    public int f6159d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f6160e = 0;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f6161f = P.f2294b;

    /* renamed from: c, reason: collision with root package name */
    public final y f6158c = new y();

    public o(F f6, k kVar) {
        this.f6156a = f6;
        this.f6157b = kVar;
    }

    @Override // k3.F
    public final void b(androidx.media3.common.b bVar) {
        bVar.n.getClass();
        String str = bVar.n;
        P4.y.k(E.i(str) == 3);
        boolean equals = bVar.equals(this.f6163h);
        k kVar = this.f6157b;
        if (!equals) {
            this.f6163h = bVar;
            this.f6162g = kVar.j(bVar) ? kVar.h(bVar) : null;
        }
        m mVar = this.f6162g;
        F f6 = this.f6156a;
        if (mVar == null) {
            f6.b(bVar);
            return;
        }
        C5387m a2 = bVar.a();
        a2.m = E.p("application/x-media3-cues");
        a2.f58924j = str;
        a2.f58930r = Long.MAX_VALUE;
        a2.f58911K = kVar.e(bVar);
        B.A(a2, f6);
    }

    @Override // k3.F
    public final void d(long j10, int i10, int i11, int i12, k3.E e10) {
        if (this.f6162g == null) {
            this.f6156a.d(j10, i10, i11, i12, e10);
            return;
        }
        P4.y.j("DRM on subtitles is not supported", e10 == null);
        int i13 = (this.f6160e - i12) - i11;
        try {
            this.f6162g.h(this.f6161f, i13, i11, l.f6150c, new n(this, j10, i10));
        } catch (RuntimeException e11) {
            if (!this.f6164i) {
                throw e11;
            }
            AbstractC0209b.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e11);
        }
        int i14 = i13 + i11;
        this.f6159d = i14;
        if (i14 == this.f6160e) {
            this.f6159d = 0;
            this.f6160e = 0;
        }
    }

    @Override // k3.F
    public final void f(y yVar, int i10, int i11) {
        if (this.f6162g == null) {
            this.f6156a.f(yVar, i10, i11);
            return;
        }
        h(i10);
        yVar.k(this.f6160e, i10, this.f6161f);
        this.f6160e += i10;
    }

    @Override // k3.F
    public final int g(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        if (this.f6162g == null) {
            return this.f6156a.g(interfaceC5383i, i10, z5);
        }
        h(i10);
        int read = interfaceC5383i.read(this.f6161f, this.f6160e, i10);
        if (read != -1) {
            this.f6160e += read;
            return read;
        }
        if (z5) {
            return -1;
        }
        throw new EOFException();
    }

    public final void h(int i10) {
        int length = this.f6161f.length;
        int i11 = this.f6160e;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f6159d;
        int max = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f6161f;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.f6159d, bArr2, 0, i12);
        this.f6159d = 0;
        this.f6160e = i12;
        this.f6161f = bArr2;
    }

    public final void i() {
        this.f6164i = true;
    }
}
