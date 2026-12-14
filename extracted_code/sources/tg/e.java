package tg;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f55205a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f55206b;

    public e(h hVar, Object obj) {
        this.f55206b = hVar;
        this.f55205a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f55206b.f55212a.success(this.f55205a);
    }
}
