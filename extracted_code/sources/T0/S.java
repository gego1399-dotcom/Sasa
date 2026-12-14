package T0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

/* loaded from: classes3.dex */
public final class S implements ComponentCallbacks2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y0.d f15313a;

    public S(Y0.d dVar) {
        this.f15313a = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f15313a.a();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f15313a.a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        this.f15313a.a();
    }
}
