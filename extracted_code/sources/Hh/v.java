package Hh;

/* loaded from: classes4.dex */
public final class v implements io.flutter.embedding.engine.renderer.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.i f6610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f6611b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f6612c;

    public v(w wVar, io.flutter.embedding.engine.renderer.i iVar, Runnable runnable) {
        this.f6612c = wVar;
        this.f6610a = iVar;
        this.f6611b = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.j
    public final void a() {
    }

    @Override // io.flutter.embedding.engine.renderer.j
    public final void b() {
        n nVar;
        this.f6610a.f47321a.removeIsDisplayingFlutterUiListener(this);
        this.f6611b.run();
        w wVar = this.f6612c;
        if ((wVar.f6621f instanceof n) || (nVar = wVar.f6620e) == null) {
            return;
        }
        nVar.b();
        n nVar2 = wVar.f6620e;
        if (nVar2 != null) {
            nVar2.d();
            wVar.removeView(wVar.f6620e);
            wVar.f6620e = null;
        }
    }
}
