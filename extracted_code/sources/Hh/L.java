package Hh;

/* loaded from: classes.dex */
public final class L implements io.flutter.embedding.engine.renderer.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f6539a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f6540b;

    public L(M m, Runnable runnable) {
        this.f6540b = m;
        this.f6539a = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.j
    public final void a() {
    }

    @Override // io.flutter.embedding.engine.renderer.j
    public final void b() {
        this.f6539a.run();
        io.flutter.embedding.engine.renderer.i iVar = this.f6540b.f6542b;
        if (iVar != null) {
            iVar.f47321a.removeIsDisplayingFlutterUiListener(this);
        }
    }
}
