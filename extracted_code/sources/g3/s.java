package g3;

import C2.P;
import F2.D;
import F2.InterfaceC0375h;
import android.net.Uri;
import c3.C1575t;

/* loaded from: classes3.dex */
public final class s implements l {

    /* renamed from: a, reason: collision with root package name */
    public final long f45189a = C1575t.f23512b.getAndIncrement();

    /* renamed from: b, reason: collision with root package name */
    public final F2.l f45190b;

    /* renamed from: c, reason: collision with root package name */
    public final int f45191c;

    /* renamed from: d, reason: collision with root package name */
    public final D f45192d;

    /* renamed from: e, reason: collision with root package name */
    public final r f45193e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f45194f;

    public s(InterfaceC0375h interfaceC0375h, F2.l lVar, int i10, r rVar) {
        this.f45192d = new D(interfaceC0375h);
        this.f45190b = lVar;
        this.f45191c = i10;
        this.f45193e = rVar;
    }

    @Override // g3.l
    public final void b() {
        this.f45192d.f4792b = 0L;
        F2.j jVar = new F2.j(this.f45192d, this.f45190b);
        try {
            jVar.a();
            Uri uri = this.f45192d.f4791a.getUri();
            uri.getClass();
            this.f45194f = this.f45193e.k(uri, jVar);
        } finally {
            P.h(jVar);
        }
    }

    @Override // g3.l
    public final void k() {
    }
}
