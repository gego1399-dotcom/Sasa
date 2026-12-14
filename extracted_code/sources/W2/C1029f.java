package W2;

import C2.P;
import android.os.Handler;
import fe.C3304a;

/* renamed from: W2.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1029f implements g3.l {

    /* renamed from: a, reason: collision with root package name */
    public final int f17330a;

    /* renamed from: b, reason: collision with root package name */
    public final y f17331b;

    /* renamed from: c, reason: collision with root package name */
    public final Va.j f17332c;

    /* renamed from: d, reason: collision with root package name */
    public final Ve.a f17333d;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1027d f17335f;

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC1028e f17336g;

    /* renamed from: h, reason: collision with root package name */
    public C1030g f17337h;

    /* renamed from: i, reason: collision with root package name */
    public k3.k f17338i;

    /* renamed from: j, reason: collision with root package name */
    public volatile boolean f17339j;

    /* renamed from: l, reason: collision with root package name */
    public volatile long f17341l;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f17334e = P.q(null);

    /* renamed from: k, reason: collision with root package name */
    public volatile long f17340k = -9223372036854775807L;

    public C1029f(int i10, y yVar, Va.j jVar, Ve.a aVar, InterfaceC1027d interfaceC1027d) {
        this.f17330a = i10;
        this.f17331b = yVar;
        this.f17332c = jVar;
        this.f17333d = aVar;
        this.f17335f = interfaceC1027d;
    }

    @Override // g3.l
    public final void b() {
        if (this.f17339j) {
            this.f17339j = false;
        }
        try {
            if (this.f17336g == null) {
                InterfaceC1028e a2 = this.f17335f.a(this.f17330a);
                this.f17336g = a2;
                this.f17334e.post(new Ch.b(this, a2.c(), this.f17336g, 10));
                InterfaceC1028e interfaceC1028e = this.f17336g;
                interfaceC1028e.getClass();
                this.f17338i = new k3.k(interfaceC1028e, 0L, -1L);
                C1030g c1030g = new C1030g(this.f17331b.f17447a, this.f17330a);
                this.f17337h = c1030g;
                c1030g.b(this.f17333d);
            }
            while (!this.f17339j) {
                if (this.f17340k != -9223372036854775807L) {
                    C1030g c1030g2 = this.f17337h;
                    c1030g2.getClass();
                    c1030g2.a(this.f17341l, this.f17340k);
                    this.f17340k = -9223372036854775807L;
                }
                C1030g c1030g3 = this.f17337h;
                c1030g3.getClass();
                k3.k kVar = this.f17338i;
                kVar.getClass();
                if (c1030g3.d(kVar, new C3304a()) == -1) {
                    break;
                }
            }
            this.f17339j = false;
            InterfaceC1028e interfaceC1028e2 = this.f17336g;
            interfaceC1028e2.getClass();
            if (interfaceC1028e2.t()) {
                Rj.J.h(this.f17336g);
                this.f17336g = null;
            }
        } catch (Throwable th2) {
            InterfaceC1028e interfaceC1028e3 = this.f17336g;
            interfaceC1028e3.getClass();
            if (interfaceC1028e3.t()) {
                Rj.J.h(this.f17336g);
                this.f17336g = null;
            }
            throw th2;
        }
    }

    @Override // g3.l
    public final void k() {
        this.f17339j = true;
    }
}
