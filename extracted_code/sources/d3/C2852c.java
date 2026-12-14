package d3;

import C2.P;
import C2.y;
import k3.E;
import k3.F;
import z2.InterfaceC5383i;

/* renamed from: d3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2852c implements F {

    /* renamed from: a, reason: collision with root package name */
    public final int f41745a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.b f41746b;

    /* renamed from: c, reason: collision with root package name */
    public final k3.m f41747c = new k3.m();

    /* renamed from: d, reason: collision with root package name */
    public final C2853d f41748d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.media3.common.b f41749e;

    /* renamed from: f, reason: collision with root package name */
    public F f41750f;

    /* renamed from: g, reason: collision with root package name */
    public long f41751g;

    public C2852c(int i10, int i11, androidx.media3.common.b bVar, C2853d c2853d) {
        this.f41745a = i11;
        this.f41746b = bVar;
        this.f41748d = c2853d;
    }

    @Override // k3.F
    public final void b(androidx.media3.common.b bVar) {
        this.f41748d.getClass();
        androidx.media3.common.b bVar2 = this.f41746b;
        if (bVar2 != null) {
            bVar = bVar.d(bVar2);
        }
        this.f41749e = bVar;
        F f6 = this.f41750f;
        String str = P.f2293a;
        f6.b(bVar);
    }

    @Override // k3.F
    public final void d(long j10, int i10, int i11, int i12, E e10) {
        long j11 = this.f41751g;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            this.f41750f = this.f41747c;
        }
        F f6 = this.f41750f;
        String str = P.f2293a;
        f6.d(j10, i10, i11, i12, e10);
    }

    @Override // k3.F
    public final void f(y yVar, int i10, int i11) {
        F f6 = this.f41750f;
        String str = P.f2293a;
        f6.c(i10, yVar);
    }

    @Override // k3.F
    public final int g(InterfaceC5383i interfaceC5383i, int i10, boolean z5) {
        F f6 = this.f41750f;
        String str = P.f2293a;
        return f6.a(interfaceC5383i, i10, z5);
    }
}
