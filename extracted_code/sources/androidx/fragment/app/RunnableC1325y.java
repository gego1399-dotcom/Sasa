package androidx.fragment.app;

/* renamed from: androidx.fragment.app.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1325y implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21643a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21644b;

    public /* synthetic */ RunnableC1325y(int i10, Object obj) {
        this.f21643a = i10;
        this.f21644b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21643a) {
            case 0:
                ((I) this.f21644b).startPostponedEnterTransition();
                break;
            default:
                ((k0) this.f21644b).z(true);
                break;
        }
    }
}
