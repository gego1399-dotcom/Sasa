package W2;

import c3.d0;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final r f17415a;

    /* renamed from: b, reason: collision with root package name */
    public final g3.p f17416b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f17417c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17418d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f17420f;

    public s(t tVar, y yVar, int i10, InterfaceC1027d interfaceC1027d) {
        this.f17420f = tVar;
        this.f17416b = new g3.p(j0.f.f(i10, "ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper "));
        d0 d0Var = new d0(tVar.f17421a, null, null);
        this.f17417c = d0Var;
        this.f17415a = new r(tVar, yVar, i10, d0Var, interfaceC1027d);
        d0Var.f23420f = tVar.f17423c;
    }

    public final void a() {
        if (this.f17418d) {
            return;
        }
        this.f17415a.f17412b.f17339j = true;
        this.f17418d = true;
        t.a(this.f17420f);
    }
}
