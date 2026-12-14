package P2;

import C2.AbstractC0209b;
import C2.y;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;
import k3.F;
import u3.C4904b;
import v3.C5018a;
import z2.C5387m;
import z2.E;
import z2.InterfaceC5383i;

/* loaded from: classes3.dex */
public final class o implements F {

    /* renamed from: f, reason: collision with root package name */
    public static final androidx.media3.common.b f12129f;

    /* renamed from: g, reason: collision with root package name */
    public static final androidx.media3.common.b f12130g;

    /* renamed from: a, reason: collision with root package name */
    public final F f12131a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.b f12132b;

    /* renamed from: c, reason: collision with root package name */
    public androidx.media3.common.b f12133c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f12134d;

    /* renamed from: e, reason: collision with root package name */
    public int f12135e;

    static {
        C5387m c5387m = new C5387m();
        c5387m.m = E.p("application/id3");
        f12129f = new androidx.media3.common.b(c5387m);
        C5387m c5387m2 = new C5387m();
        c5387m2.m = E.p("application/x-emsg");
        f12130g = new androidx.media3.common.b(c5387m2);
    }

    public o(F f6, int i10) {
        this.f12131a = f6;
        if (i10 == 1) {
            this.f12132b = f12129f;
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException(j0.f.f(i10, "Unknown metadataType: "));
            }
            this.f12132b = f12130g;
        }
        this.f12134d = new byte[0];
        this.f12135e = 0;
    }

    @Override // k3.F
    public final void b(androidx.media3.common.b bVar) {
        this.f12133c = bVar;
        this.f12131a.b(this.f12132b);
    }

    @Override // k3.F
    public final void d(long j10, int i10, int i11, int i12, k3.E e10) {
        this.f12133c.getClass();
        int i13 = this.f12135e - i12;
        y yVar = new y(Arrays.copyOfRange(this.f12134d, i13 - i11, i13));
        byte[] bArr = this.f12134d;
        System.arraycopy(bArr, i13, bArr, 0, i12);
        this.f12135e = i12;
        String str = this.f12133c.n;
        androidx.media3.common.b bVar = this.f12132b;
        String str2 = bVar.n;
        String str3 = bVar.n;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.f12133c.n)) {
                AbstractC0209b.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f12133c.n);
                return;
            }
            C5018a h6 = C4904b.h(yVar);
            androidx.media3.common.b a2 = h6.a();
            if (a2 == null || !Objects.equals(str3, a2.n)) {
                AbstractC0209b.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + h6.a());
                return;
            }
            byte[] c2 = h6.c();
            c2.getClass();
            yVar = new y(c2);
        }
        int a10 = yVar.a();
        F f6 = this.f12131a;
        f6.c(a10, yVar);
        f6.d(j10, i10, a10, 0, e10);
    }

    @Override // k3.F
    public final void f(y yVar, int i10, int i11) {
        int i12 = this.f12135e + i10;
        byte[] bArr = this.f12134d;
        if (bArr.length < i12) {
            this.f12134d = Arrays.copyOf(bArr, (i12 / 2) + i12);
        }
        yVar.k(this.f12135e, i10, this.f12134d);
        this.f12135e += i10;
    }

    @Override // k3.F
    public final int g(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        int i11 = this.f12135e + i10;
        byte[] bArr = this.f12134d;
        if (bArr.length < i11) {
            this.f12134d = Arrays.copyOf(bArr, (i11 / 2) + i11);
        }
        int read = interfaceC5383i.read(this.f12134d, this.f12135e, i10);
        if (read != -1) {
            this.f12135e += read;
            return read;
        }
        if (z5) {
            return -1;
        }
        throw new EOFException();
    }
}
