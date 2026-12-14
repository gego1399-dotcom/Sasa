package androidx.fragment.app;

/* renamed from: androidx.fragment.app.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1323w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f21637a;

    public /* synthetic */ RunnableC1323w(I i10) {
        this.f21637a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I i10 = this.f21637a;
        D0 d02 = i10.mViewLifecycleOwner;
        d02.f21383f.b(i10.mSavedViewRegistryState);
        i10.mSavedViewRegistryState = null;
    }
}
