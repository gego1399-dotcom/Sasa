package nh;

/* loaded from: classes4.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f53091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f53092b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f53093c;

    public n(p pVar, e eVar, io.flutter.plugin.common.a aVar) {
        this.f53093c = pVar;
        this.f53091a = eVar;
        this.f53092b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (p.f53101f) {
            p.a(this.f53093c, this.f53091a);
        }
        this.f53092b.success(null);
    }
}
