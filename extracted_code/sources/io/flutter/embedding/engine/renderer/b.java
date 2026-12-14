package io.flutter.embedding.engine.renderer;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47287a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47288b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f47287a = i10;
        this.f47288b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47287a) {
            case 0:
                ((FlutterRenderer$ImageReaderSurfaceProducer) this.f47288b).lambda$dequeueImage$0();
                break;
            default:
                ((g) this.f47288b).getClass();
                break;
        }
    }
}
