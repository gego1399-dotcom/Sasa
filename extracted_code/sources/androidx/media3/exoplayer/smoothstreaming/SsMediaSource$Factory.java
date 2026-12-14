package androidx.media3.exoplayer.smoothstreaming;

import F2.InterfaceC0374g;
import Je.c;
import P4.y;
import R6.p;
import W2.o;
import a4.C1123a;
import c3.AbstractC1557a;
import c3.InterfaceC1549B;
import g3.r;
import io.sentry.util.g;
import java.util.List;
import x5.f;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class SsMediaSource$Factory implements InterfaceC1549B {

    /* renamed from: a, reason: collision with root package name */
    public final p f21859a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0374g f21860b;

    /* renamed from: c, reason: collision with root package name */
    public final C1123a f21861c;

    /* renamed from: d, reason: collision with root package name */
    public c f21862d;

    /* renamed from: e, reason: collision with root package name */
    public final f f21863e;

    /* renamed from: f, reason: collision with root package name */
    public final long f21864f;

    public SsMediaSource$Factory(InterfaceC0374g interfaceC0374g) {
        p pVar = new p(interfaceC0374g);
        this.f21859a = pVar;
        this.f21860b = interfaceC0374g;
        this.f21862d = new c();
        this.f21863e = new f(12);
        this.f21864f = 30000L;
        this.f21861c = new C1123a(13);
        pVar.f13780b = true;
    }

    @Override // c3.InterfaceC1549B
    public final void a(g gVar) {
        this.f21859a.f13782d = gVar;
    }

    @Override // c3.InterfaceC1549B
    public final AbstractC1557a c(C5398y c5398y) {
        c5398y.f58972b.getClass();
        r oVar = new o(11);
        List list = c5398y.f58972b.f58966c;
        return new Z2.c(c5398y, this.f21860b, !list.isEmpty() ? new V2.r(0, oVar, list) : oVar, this.f21859a, this.f21861c, this.f21862d.c(c5398y), this.f21863e, this.f21864f);
    }

    @Override // c3.InterfaceC1549B
    public final void d(boolean z5) {
        this.f21859a.f13780b = z5;
    }

    @Override // c3.InterfaceC1549B
    public final InterfaceC1549B e(c cVar) {
        y.s(cVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f21862d = cVar;
        return this;
    }
}
