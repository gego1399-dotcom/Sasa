package androidx.media3.exoplayer.dash;

import E6.m;
import F2.InterfaceC0374g;
import Je.c;
import L2.i;
import M2.e;
import P4.y;
import V2.r;
import a4.C1123a;
import c3.AbstractC1557a;
import c3.InterfaceC1549B;
import io.sentry.util.g;
import java.util.List;
import x5.f;
import z2.C5398y;

/* loaded from: classes3.dex */
public final class DashMediaSource$Factory implements InterfaceC1549B {

    /* renamed from: a, reason: collision with root package name */
    public final m f21821a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0374g f21822b;

    /* renamed from: c, reason: collision with root package name */
    public c f21823c;

    /* renamed from: d, reason: collision with root package name */
    public final C1123a f21824d;

    /* renamed from: e, reason: collision with root package name */
    public final f f21825e;

    /* renamed from: f, reason: collision with root package name */
    public final long f21826f;

    /* renamed from: g, reason: collision with root package name */
    public final long f21827g;

    public DashMediaSource$Factory(InterfaceC0374g interfaceC0374g) {
        Dc.c cVar = new Dc.c(11, false);
        cVar.f3498c = new g(2);
        m mVar = new m();
        mVar.f4072c = cVar;
        mVar.f4071b = interfaceC0374g;
        mVar.f4070a = 1;
        this.f21821a = mVar;
        this.f21822b = interfaceC0374g;
        this.f21823c = new c();
        this.f21825e = new f(12);
        this.f21826f = 30000L;
        this.f21827g = 5000000L;
        this.f21824d = new C1123a(13);
        ((Dc.c) mVar.f4072c).f3497b = true;
    }

    @Override // c3.InterfaceC1549B
    public final void a(g gVar) {
        Dc.c cVar = (Dc.c) this.f21821a.f4072c;
        cVar.getClass();
        cVar.f3498c = gVar;
    }

    @Override // c3.InterfaceC1549B
    public final void b() {
        ((Dc.c) this.f21821a.f4072c).getClass();
    }

    @Override // c3.InterfaceC1549B
    public final AbstractC1557a c(C5398y c5398y) {
        c5398y.f58972b.getClass();
        e eVar = new e();
        List list = c5398y.f58972b.f58966c;
        return new i(c5398y, this.f21822b, !list.isEmpty() ? new r(0, eVar, list) : eVar, this.f21821a, this.f21824d, this.f21823c.c(c5398y), this.f21825e, this.f21826f, this.f21827g);
    }

    @Override // c3.InterfaceC1549B
    public final void d(boolean z5) {
        ((Dc.c) this.f21821a.f4072c).f3497b = z5;
    }

    @Override // c3.InterfaceC1549B
    public final InterfaceC1549B e(c cVar) {
        y.s(cVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f21823c = cVar;
        return this;
    }
}
